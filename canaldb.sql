
DROP TABLE IF EXISTS `t_employee`;
CREATE TABLE `t_employee`  (
  `e_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '员工id',
  `e_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '员工姓名',
  `e_age` int(11) NOT NULL DEFAULT 0 COMMENT '员工年龄',
  PRIMARY KEY (`e_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

INSERT INTO `t_employee` VALUES (1, '任肥肥', 41);
INSERT INTO `t_employee` VALUES (2, '侯胖胖', 42);
INSERT INTO `t_employee` VALUES (3, '乔豆豆', 40);
