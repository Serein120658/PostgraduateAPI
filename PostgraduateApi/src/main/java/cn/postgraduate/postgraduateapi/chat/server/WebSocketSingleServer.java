package cn.postgraduate.postgraduateapi.chat.server;

import cn.postgraduate.postgraduateapi.chat.service.WebSocketSingleService;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.util.JSONPObject;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.ServerEndpoint;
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

    //
    private static WebSocketSingleService webSocketSingleService;

    @Autowired
    public void setWebSocketSingleService(WebSocketSingleService webSocketSingleService) {
        WebSocketSingleServer.webSocketSingleService = webSocketSingleService;
    }

    // 使用map存储所有连接的session
    private static final Map<String, Session> sessionMap = new ConcurrentHashMap<>();

    // 连接成功后，执行该方法
    @OnOpen
    public void onOpen(Session session) {
        String userId = session.getQueryString();
        // 将userId=拆分
        userId = userId.substring(userId.indexOf("=") + 1);
        sessionMap.put(userId, session);
        log.debug("New WebSocket connection: " + userId);
    }

    // 处理文本新消息
    @OnMessage
    public void onMessage(String message, Session session) {
        // 从session中获取到用户的id
        log.debug("Received message: " + message);

        ObjectMapper mapper = new ObjectMapper();
        try {
            JsonNode jsonNode = mapper.readTree(message);
            String receiverId = jsonNode.get("receiverId").asText();
            String content = jsonNode.get("content").asText();
            log.debug("Received message from user: " + receiverId);

            Session recipientSession = sessionMap.get(receiverId);
            if (recipientSession != null && recipientSession.isOpen()) {
                recipientSession.getBasicRemote().sendText(content);
                log.debug("消息已转发给用户: " + receiverId);
            } else {
                log.debug("接收者未找到或未连接: " + receiverId);
            }
        } catch (IOException e) {
            log.error("处理消息失败", e);
        }




    }




    @Override
    public void afterPropertiesSet() throws Exception {

    }
}
