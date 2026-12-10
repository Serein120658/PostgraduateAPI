package cn.postgraduate.postgraduateapi.websocket.server;

import cn.postgraduate.postgraduateapi.websocket.service.WebSocketSingleService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 私聊服务器
 */

@Slf4j
@Component   // 将当前类注入到spring容器中
@ServerEndpoint("/imsinglechat")
public class WebSocketSingleServer implements InitializingBean {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private static WebSocketSingleService webSocketSingleService;

    @Autowired
    public void setWebSocketSingleService(WebSocketSingleService webSocketSingleService) {
        WebSocketSingleServer.webSocketSingleService = webSocketSingleService;
    }

    // 使用map存储所有连接的session
    private static final Map<String, Session> sessionMap = new ConcurrentHashMap<>();

    private record ForwardMessage(String senderId, String content) {
    }

    // 连接成功后，执行该方法
    @OnOpen
    public void onOpen(Session session) {
        var userId = extractUserId(session);
        if (userId != null) {
            sessionMap.put(userId, session);
            log.debug("New WebSocket connection: {}", userId);
        }
    }

    @OnClose
    public void onClose(Session session) {
        var userId = extractUserId(session);
        if (userId != null) {
            sessionMap.remove(userId, session);
            log.debug("Closed WebSocket connection: {}", userId);
        }
    }

    // 处理文本新消息
    @OnMessage
    public void onMessage(String message, Session session) {
        log.debug("Received message: {}", message);

        try {
            // 获取当前会话的用户id
            var userId = extractUserId(session);
            if (userId == null) {
                log.warn("Missing userId query parameter on session: {}", session.getId());
                return;
            }
            log.debug("Received message from user: {}", userId);

            var jsonNode = OBJECT_MAPPER.readTree(message);
            var receiverId = jsonNode.get("receiverId").asText();
            var content = jsonNode.get("content").asText();

            // 如果转发的是自己，那么就不需要转发消息了
            if (userId.equals(receiverId)) {
                // 理论上将消息存在数据库中，但是微信不是这样做的
                log.debug("消息来自自己: {}", receiverId);
                return;
            }

            var recipientSession = sessionMap.get(receiverId);
            if (recipientSession != null && recipientSession.isOpen()) {
                // 转发的时候将当前会话的用户id也发送过去
                var payload = OBJECT_MAPPER.writeValueAsString(new ForwardMessage(userId, content));
                // 将消息转发给对应的好友
                recipientSession.getBasicRemote().sendText(payload);
            } else {
                log.debug("接收者未找到或未连接: {}", receiverId);
            }
        } catch (IOException e) {
            log.error("处理消息失败", e);
        }
    }

    private static String extractUserId(Session session) {
        var query = session.getQueryString();
        if (query == null || query.isBlank()) {
            return null;
        }
        var eqIdx = query.indexOf('=');
        return eqIdx >= 0 ? query.substring(eqIdx + 1) : query;
    }

    @Override
    public void afterPropertiesSet() throws Exception {

    }
}
