/*
 Navicat Premium Dump SQL

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 110402 (11.4.2-MariaDB-log)
 Source Host           : localhost:3306
 Source Schema         : postgraduate

 Target Server Type    : MySQL
 Target Server Version : 110402 (11.4.2-MariaDB-log)
 File Encoding         : 65001

 Date: 31/10/2024 15:32:31
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for file
-- ----------------------------
DROP TABLE IF EXISTS `file`;
CREATE TABLE `file`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `file_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `original_file_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `file_size` bigint NULL DEFAULT NULL,
  `file_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `file_path` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `note_id` bigint NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 145 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of file
-- ----------------------------
INSERT INTO `file` VALUES (39, '20240802171246850.jpg', '微信图片_20240802170628.jpg', 664749, 'image/jpeg', '/img/20240802171246850.jpg', 19);
INSERT INTO `file` VALUES (40, '20240802171246871.jpg', '微信图片_20240802170601.jpg', 683706, 'image/jpeg', '/img/20240802171246871.jpg', 19);
INSERT INTO `file` VALUES (41, '20240802171246887.jpg', '微信图片_20240802170711.jpg', 350736, 'image/jpeg', '/img/20240802171246887.jpg', 19);
INSERT INTO `file` VALUES (42, '20240802171246912.jpg', '微信图片_20240802170721.jpg', 345428, 'image/jpeg', '/img/20240802171246912.jpg', 19);
INSERT INTO `file` VALUES (43, '20240802171246932.jpg', '微信图片_20240802170717.jpg', 268940, 'image/jpeg', '/img/20240802171246932.jpg', 19);
INSERT INTO `file` VALUES (44, '20240802201535713.jpg', '1 (11).jpg', 115111, 'image/jpeg', '/img/20240802201535713.jpg', 20);
INSERT INTO `file` VALUES (45, '20240802201535729.jpg', 'SONG YUQI.jpg', 96707, 'image/jpeg', '/img/20240802201535729.jpg', 20);
INSERT INTO `file` VALUES (46, '20240802201535738.jpg', '0077tovwgy1hf2m4qco0vj311y1kwdpy.jpg', 383414, 'image/jpeg', '/img/20240802201535738.jpg', 20);
INSERT INTO `file` VALUES (47, '20240802201535748.png', 'bgk.png', 4106327, 'image/png', '/img/20240802201535748.png', 20);
INSERT INTO `file` VALUES (48, '20240802203342242.png', 'bgk.png', 4106327, 'image/png', '/img/20240802203342242.png', 21);
INSERT INTO `file` VALUES (49, '20240802203342256.jpg', '1 (14).jpg', 221644, 'image/jpeg', '/img/20240802203342256.jpg', 21);
INSERT INTO `file` VALUES (50, '20240802203342270.jpg', '1 (16).jpg', 361434, 'image/jpeg', '/img/20240802203342270.jpg', 21);
INSERT INTO `file` VALUES (51, '20240802203342281.jpg', '1 (10).jpg', 257343, 'image/jpeg', '/img/20240802203342281.jpg', 21);
INSERT INTO `file` VALUES (63, '20240803155820001.png', '登录前后端交互流程图.png', 924998, 'image/png', '/img/20240803155820001.png', 28);
INSERT INTO `file` VALUES (64, '20240803155820014.jpg', '1 (64).jpg', 1700028, 'image/jpeg', '/img/20240803155820014.jpg', 28);
INSERT INTO `file` VALUES (65, '20240803155820025.jpg', '微.jpg', 407394, 'image/jpeg', '/img/20240803155820025.jpg', 28);
INSERT INTO `file` VALUES (66, '20240804115103221.jpg', 'swans-7736415.jpg', 9418407, 'image/jpeg', '/img/20240804115103221.jpg', 29);
INSERT INTO `file` VALUES (67, '20240804115103245.jpg', '878e8356-c167-4174-9b4d-ae5b196c03d0.jpg', 69372, 'image/jpeg', '/img/20240804115103245.jpg', 29);
INSERT INTO `file` VALUES (68, '20240804115103248.jpg', '1 (52).jpg', 2291976, 'image/jpeg', '/img/20240804115103248.jpg', 29);
INSERT INTO `file` VALUES (69, '20240805091653209.jpg', '1 (17).jpg', 225017, 'image/jpeg', '/img/20240805091653209.jpg', 30);
INSERT INTO `file` VALUES (70, '20240805091653223.jpg', 'A Man.jpg', 42728, 'image/jpeg', '/img/20240805091653223.jpg', 30);
INSERT INTO `file` VALUES (71, '20240805092647996.jpg', 'text3915e3341f02a0051532430b757272f0.jpg', 479094, 'image/jpeg', '/img/20240805092647996.jpg', 31);
INSERT INTO `file` VALUES (72, '20240805092648011.jpg', '3.jpg', 299823, 'image/jpeg', '/img/20240805092648011.jpg', 31);
INSERT INTO `file` VALUES (73, '20240805093534322.jpg', '1 (57).jpg', 2400653, 'image/jpeg', '/img/20240805093534322.jpg', 32);
INSERT INTO `file` VALUES (74, '20240805093534337.jpg', '1 (82).jpg', 2325550, 'image/jpeg', '/img/20240805093534337.jpg', 32);
INSERT INTO `file` VALUES (75, '20240805093534350.jpg', '1 (4).jpg', 207282, 'image/jpeg', '/img/20240805093534350.jpg', 32);
INSERT INTO `file` VALUES (76, '20240805093534361.jpg', '1 (9).jpg', 302325, 'image/jpeg', '/img/20240805093534361.jpg', 32);
INSERT INTO `file` VALUES (77, '20240805144809890.jpg', '1 (13).jpg', 275343, 'image/jpeg', '/img/20240805144809890.jpg', 33);
INSERT INTO `file` VALUES (78, '20240805144809913.jpg', '1 (7).jpg', 535994, 'image/jpeg', '/img/20240805144809913.jpg', 33);
INSERT INTO `file` VALUES (79, '20240806160723423.jpg', '微信图片_20230403112208.jpg', 72544, 'image/jpeg', '/img/20240806160723423.jpg', 36);
INSERT INTO `file` VALUES (80, '20240806160723446.jpg', '2.jpg', 113235, 'image/jpeg', '/img/20240806160723446.jpg', 36);
INSERT INTO `file` VALUES (81, '20240806160723454.jpg', 'do not repost.jpg', 86448, 'image/jpeg', '/img/20240806160723454.jpg', 36);
INSERT INTO `file` VALUES (82, '20240807090058805.jpg', '微信图片_20240806203216.jpg', 3301752, 'image/jpeg', '/img/20240807090058805.jpg', 37);
INSERT INTO `file` VALUES (83, '20240807090058822.jpg', '微信图片_20240806203226.jpg', 3329952, 'image/jpeg', '/img/20240807090058822.jpg', 37);
INSERT INTO `file` VALUES (84, '20240807090058836.jpg', '微信图片_20240806203229.jpg', 3199332, 'image/jpeg', '/img/20240807090058836.jpg', 37);
INSERT INTO `file` VALUES (85, '20240807152319075.jpg', '微信图片_20240606092641.jpg', 1350580, 'image/jpeg', '/img/20240807152319075.jpg', 43);
INSERT INTO `file` VALUES (86, '20240807152319103.jpg', '2a59acd3-755d-4456-b0ad-d074a8478037.jpg', 56653, 'image/jpeg', '/img/20240807152319103.jpg', 43);
INSERT INTO `file` VALUES (87, '20240807152319110.jpg', '3a7c34b3-417f-49d9-a268-73386d0605ae.jpg', 29140, 'image/jpeg', '/img/20240807152319110.jpg', 43);
INSERT INTO `file` VALUES (95, '20240808111417409.jpg', '71a86616-2e79-4f3a-a468-50d8a92202e4.jpg', 73926, 'image/jpeg', '/img/20240808111417409.jpg', 47);
INSERT INTO `file` VALUES (96, '20240808111417416.jpg', '1f7a7683-7168-45bb-b9f6-810c6e102d56.jpg', 112492, 'image/jpeg', '/img/20240808111417416.jpg', 47);
INSERT INTO `file` VALUES (97, '20240808111417425.jpg', '46215b27-edf9-4091-af8d-3d073c68961d.jpg', 109844, 'image/jpeg', '/img/20240808111417425.jpg', 47);
INSERT INTO `file` VALUES (98, '20240808111417429.jpg', 'c9ce9d14-f321-4d43-9adb-d77549213b66.jpg', 97742, 'image/jpeg', '/img/20240808111417429.jpg', 47);
INSERT INTO `file` VALUES (99, '20240808111417442.jpg', 'ac0f73bb-480b-4a8e-b785-8db381f6dc78.jpg', 220738, 'image/jpeg', '/img/20240808111417442.jpg', 47);
INSERT INTO `file` VALUES (100, '20240808142906017.jpg', 'd80e6702-ee26-4246-a090-b7b3154d123c.jpg', 68219, 'image/jpeg', '/img/20240808142906017.jpg', 48);
INSERT INTO `file` VALUES (101, '20240808142906027.jpg', '下载.jpg', 43769, 'image/jpeg', '/img/20240808142906027.jpg', 48);
INSERT INTO `file` VALUES (102, '20240808142906035.jpg', 'e325b79a-6345-48b2-a6e9-cd57ace61890.jpg', 69547, 'image/jpeg', '/img/20240808142906035.jpg', 48);
INSERT INTO `file` VALUES (103, '20240808144710155.png', '很难实现编辑功能呐.png', 718974, 'image/png', '/img/20240808144710155.png', 49);
INSERT INTO `file` VALUES (109, '20240808160804631.jpg', '3a238386-eff3-4333-b4fe-02ad189a5d74.jpg', 97103, 'image/jpeg', '/img/20240808160804631.jpg', 53);
INSERT INTO `file` VALUES (110, '20240808160804638.jpg', '46215b27-edf9-4091-af8d-3d073c68961d.jpg', 109844, 'image/jpeg', '/img/20240808160804638.jpg', 53);
INSERT INTO `file` VALUES (111, '20240809095705851.png', '微信图片_20240809095641.png', 105071, 'image/png', '/img/20240809095705851.png', 54);
INSERT INTO `file` VALUES (117, 'Postgraduate_20240809115116.png', '微信图片_20240809095641.png', 105071, 'image/png', '/img/Postgraduate_20240809115116.png', 57);
INSERT INTO `file` VALUES (118, 'Postgraduate_20240809115116.jpg', '3a238386-eff3-4333-b4fe-02ad189a5d74.jpg', 97103, 'image/jpeg', '/img/Postgraduate_20240809115116.jpg', 57);
INSERT INTO `file` VALUES (125, 'Postgraduate_20240809121601380.jpg', '46215b27-edf9-4091-af8d-3d073c68961d.jpg', 109844, 'image/jpeg', '/img/Postgraduate_20240809121601380.jpg', 60);
INSERT INTO `file` VALUES (126, 'Postgraduate_20240809121601390.png', '微信图片_20240809095641.png', 105071, 'image/png', '/img/Postgraduate_20240809121601390.png', 60);
INSERT INTO `file` VALUES (127, 'Postgraduate_20240809121601400.jpg', '3a7c34b3-417f-49d9-a268-73386d0605ae.jpg', 29140, 'image/jpeg', '/img/Postgraduate_20240809121601400.jpg', 60);
INSERT INTO `file` VALUES (128, 'Postgraduate_20240809201322013.jpg', '3a238386-eff3-4333-b4fe-02ad189a5d74.jpg', 97103, 'image/jpeg', '/img/Postgraduate_20240809201322013.jpg', 61);
INSERT INTO `file` VALUES (129, 'Postgraduate_20240809201322021.jpg', 'YuQi.jpg', 69555, 'image/jpeg', '/img/Postgraduate_20240809201322021.jpg', 61);
INSERT INTO `file` VALUES (130, 'Postgraduate_20240809201322024.png', '微信图片_20240809201137.png', 135832, 'image/png', '/img/Postgraduate_20240809201322024.png', 61);
INSERT INTO `file` VALUES (131, 'Postgraduate_20240810160230279.png', 'noteDetail.png', 718303, 'image/png', '/img/Postgraduate_20240810160230279.png', 62);
INSERT INTO `file` VALUES (132, 'Postgraduate_20240810160230291.png', '下载.png', 384575, 'image/png', '/img/Postgraduate_20240810160230291.png', 62);
INSERT INTO `file` VALUES (133, 'Postgraduate_20240812163543923.png', 'websocket.png', 567279, 'image/png', '/img/Postgraduate_20240812163543923.png', 63);
INSERT INTO `file` VALUES (134, 'Postgraduate_20240812163543942.png', 'websocket1.png', 391655, 'image/png', '/img/Postgraduate_20240812163543942.png', 63);
INSERT INTO `file` VALUES (135, 'Postgraduate_20240813162124695.png', 'websocket1.0.png', 264121, 'image/png', '/img/Postgraduate_20240813162124695.png', 64);
INSERT INTO `file` VALUES (136, 'Postgraduate_20240814174348039.png', '微信图片_20240814174059.png', 320222, 'image/png', '/img/Postgraduate_20240814174348039.png', 65);
INSERT INTO `file` VALUES (137, 'Postgraduate_20240814174348050.png', '微信图片_20240814174108.png', 417292, 'image/png', '/img/Postgraduate_20240814174348050.png', 65);
INSERT INTO `file` VALUES (138, 'Postgraduate_20240817165455391.png', '微信图片_20240817165240.png', 249112, 'image/png', '/img/Postgraduate_20240817165455391.png', 66);
INSERT INTO `file` VALUES (139, 'Postgraduate_20240817165455405.png', '微信图片_20240817165245.png', 378889, 'image/png', '/img/Postgraduate_20240817165455405.png', 66);
INSERT INTO `file` VALUES (140, 'Postgraduate_20240817165455409.png', '微信图片_20240817165435.png', 378506, 'image/png', '/img/Postgraduate_20240817165455409.png', 66);
INSERT INTO `file` VALUES (141, 'Postgraduate_20240828203608588.jpg', '微信图片_20240828203306.jpg', 251101, 'image/jpeg', '/img/Postgraduate_20240828203608588.jpg', 67);
INSERT INTO `file` VALUES (142, 'Postgraduate_20240828203608603.jpg', '微信图片_20240828203242.jpg', 446767, 'image/jpeg', '/img/Postgraduate_20240828203608603.jpg', 67);
INSERT INTO `file` VALUES (143, 'Postgraduate_20240828203608608.jpg', '微信图片_20240828203301.jpg', 272457, 'image/jpeg', '/img/Postgraduate_20240828203608608.jpg', 67);
INSERT INTO `file` VALUES (144, 'Postgraduate_20241031153101688.png', '微信图片_20241031153025.png', 1173465, 'image/png', '/img/Postgraduate_20241031153101688.png', 68);

-- ----------------------------
-- Table structure for friendships
-- ----------------------------
DROP TABLE IF EXISTS `friendships`;
CREATE TABLE `friendships`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL,
  `friend_id` bigint NOT NULL,
  `status` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '好友状态',
  `created_at` datetime NOT NULL DEFAULT current_timestamp,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_friendships_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_friendships_friend_id`(`friend_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of friendships
-- ----------------------------
INSERT INTO `friendships` VALUES (1, 1, 2, 'accepted', '2023-04-05 10:30:00');
INSERT INTO `friendships` VALUES (2, 2, 1, 'accepted', '2023-04-05 10:30:00');
INSERT INTO `friendships` VALUES (3, 1, 1, 'accepted', '2024-08-13 15:48:35');
INSERT INTO `friendships` VALUES (4, 1, 3, 'accepted', '2024-08-28 19:50:41');
INSERT INTO `friendships` VALUES (5, 3, 1, 'accepted', '2024-08-28 19:51:03');

-- ----------------------------
-- Table structure for messages
-- ----------------------------
DROP TABLE IF EXISTS `messages`;
CREATE TABLE `messages`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `sender_id` bigint NOT NULL,
  `receiver_id` bigint NOT NULL,
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `message_type` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '消息类型',
  `created_at` datetime NOT NULL DEFAULT current_timestamp,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_messages_sender_id`(`sender_id` ASC) USING BTREE,
  INDEX `idx_messages_receiver_id`(`receiver_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of messages
-- ----------------------------

-- ----------------------------
-- Table structure for note
-- ----------------------------
DROP TABLE IF EXISTS `note`;
CREATE TABLE `note`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `description` varchar(1024) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `created_time` timestamp NULL DEFAULT current_timestamp,
  `updated_at` timestamp NULL DEFAULT current_timestamp ON UPDATE CURRENT_TIMESTAMP,
  `user_id` bigint NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 69 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of note
-- ----------------------------
INSERT INTO `note` VALUES (19, '计算机网络', '今天也是元气满满的一天，请保持继续加油！', '2024-08-02 17:12:46', '2024-08-02 17:12:46', 1);
INSERT INTO `note` VALUES (20, '若是月亮还没来', '今天实现了文件上传，后端代码重构为三层，以及渲染今日笔记列表！加油，小哥哥', '2024-08-02 20:15:35', '2024-08-02 20:15:35', 1);
INSERT INTO `note` VALUES (21, '再次重构后端代码', '更加简化controller层', '2024-08-02 20:33:42', '2024-08-02 20:33:42', 1);
INSERT INTO `note` VALUES (28, '又有新bug', '泛黄的照片，将岁月的痕迹刻画成美丽的故事。', '2024-08-03 15:58:19', '2024-08-03 15:58:19', 1);
INSERT INTO `note` VALUES (29, '怎样才能解决这个bug呢', '如何实现今日笔记和昨日笔记不冲突', '2024-08-04 11:51:03', '2024-08-04 11:51:03', 1);
INSERT INTO `note` VALUES (30, '更改图的存放路径', '一开始放入项目默认的静态文件夹下，不会动态加载，虽然上传成功了，但是前端要想获取，每次都要重启springboot项目。', '2024-08-05 09:16:53', '2024-08-05 09:16:53', 1);
INSERT INTO `note` VALUES (31, '二次测试', '将文件传递到自己配置的静态资源文件夹下', '2024-08-05 09:26:47', '2024-08-05 09:26:47', 1);
INSERT INTO `note` VALUES (32, '切换账号进行测试', '测试文件的上传是否存在问题', '2024-08-05 09:35:34', '2024-08-05 09:35:34', 2);
INSERT INTO `note` VALUES (33, '测试', '简单测试', '2024-08-05 14:48:09', '2024-08-05 14:48:09', 1);
INSERT INTO `note` VALUES (36, '测试修改的组件是否还能继续使用', '不理解为什么就出问题了', '2024-08-06 16:07:23', '2024-08-06 16:07:23', 1);
INSERT INTO `note` VALUES (37, '放纵', '黄梅时节家家雨，青草池塘处处蛙。有约不来过夜半，闲敲棋子落灯花。', '2024-08-07 09:00:58', '2024-08-07 09:00:58', 1);
INSERT INTO `note` VALUES (43, '真难实现', '西八', '2024-08-07 15:23:19', '2024-08-07 15:23:19', 1);
INSERT INTO `note` VALUES (47, '北风', '想你的风也是吹到了海岸线！', '2024-08-08 11:14:17', '2024-08-08 11:14:17', 1);
INSERT INTO `note` VALUES (48, '出现小bug', '没有笔记是一种情况，有笔记是一种情况，但是效果都一样的，只不过重复的代码比较多，但是又不想修改，因为是前端的，否则封装为一个专门的工具组件，点击调用即可。', '2024-08-08 14:29:06', '2024-08-08 14:29:06', 1);
INSERT INTO `note` VALUES (49, '编辑功能不好实现', '数据格式相差甚大，因此考虑搁置', '2024-08-08 14:47:10', '2024-08-08 14:47:10', 1);
INSERT INTO `note` VALUES (53, '再次测试', '简单不简单', '2024-08-08 16:08:04', '2024-08-08 16:08:04', 2);
INSERT INTO `note` VALUES (60, '模块分离', '前面的用户模块和笔记模块是重合在一起的，业务就不清晰。所以重新构建', '2024-08-09 12:16:01', '2024-08-09 12:16:01', 1);
INSERT INTO `note` VALUES (61, '模块分离成功', '将用户模块和笔记模块分离成功，重新设计了接口和修改前端的请求接口。🎉🎉🎉🎉🎉cheers!', '2024-08-09 20:13:22', '2024-08-09 20:13:22', 1);
INSERT INTO `note` VALUES (62, '文件下载实现', '美化了弹框和添加文件的下载', '2024-08-10 16:02:30', '2024-08-10 16:02:30', 1);
INSERT INTO `note` VALUES (63, 'websocket第一步', '实现第一步，前端通过ws创建websocket实例，传入好友的id,以及发送给好友的消息内容。如何发送给对应的好友，待实现。', '2024-08-12 16:35:43', '2024-08-12 16:35:43', 1);
INSERT INTO `note` VALUES (64, '好友列表', '不再使用静态的纯页面，使用接口获取好友列表。', '2024-08-13 16:21:24', '2024-08-13 16:21:24', 1);
INSERT INTO `note` VALUES (65, 'WebSocket第二步', '重新制作了前端聊天页面，实现好友之间的简单聊天，不过还存在很多的问题，逻辑上还有不少的问题，因此，后续需要慢慢优化。对于消息的转发也存在很大的问题，', '2024-08-14 17:43:48', '2024-08-14 17:43:48', 2);
INSERT INTO `note` VALUES (66, '存储聊天记录', '可以将聊天记录放在vue中了，好处在于，我点击不同的用户可以获取对应的聊天记录和内容，遗憾的是还有一个bug，就像是需要建立连接，我发送给你消息，如果你没有回，那么我们就不能实时聊天。效果在下面，估计是存聊天记录的问题，有时间修改一下bug。服务端转发是没有问题的。', '2024-08-17 16:54:55', '2024-08-17 16:54:55', 2);
INSERT INTO `note` VALUES (67, '今天的笔记', '红黑树', '2024-08-28 20:36:08', '2024-08-28 20:36:08', 3);
INSERT INTO `note` VALUES (68, 'AI模块', '尝试在点击悬浮球之后，添加模型选择，发送消息', '2024-10-31 15:31:01', '2024-10-31 15:31:01', 1);

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `sex` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `age` int NULL DEFAULT NULL,
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `nickname` varchar(24) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, '宋雨琦', '123456', 'null', '17808700887', NULL, NULL, NULL, NULL, '/img/avatar.jpg', '宋小狗');
INSERT INTO `user` VALUES (2, 'Jobs Steve', '1234567', NULL, '19050400754', NULL, NULL, NULL, NULL, '/img/avatarTest.jpg', '小欢喜');
INSERT INTO `user` VALUES (3, 'serein', '123456', NULL, '15088887676', NULL, NULL, NULL, NULL, '/img/avatarTest1.jpg', '晴空雨');

SET FOREIGN_KEY_CHECKS = 1;
