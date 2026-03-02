-- ----------------------------
-- Table structure for certifications
-- ----------------------------
DROP TABLE IF EXISTS `certifications`;
CREATE TABLE `certifications`
(
    `certification_id`    bigint                                                       NOT NULL AUTO_INCREMENT,
    `certification_level` int                                                          NOT NULL,
    `certification_name`  varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
    PRIMARY KEY (`certification_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of certifications
-- ----------------------------
INSERT INTO `certifications`
VALUES (1, 1, 'Trình độ tiếng nhật cấp 1');
INSERT INTO `certifications`
VALUES (2, 2, 'Trình độ tiếng nhật cấp 2');
INSERT INTO `certifications`
VALUES (3, 3, 'Trình độ tiếng nhật cấp 3');
INSERT INTO `certifications`
VALUES (4, 4, 'Trình độ tiếng nhật cấp 4');
INSERT INTO `certifications`
VALUES (5, 5, 'Trình độ tiếng nhật cấp 5');

-- ----------------------------
-- Table structure for departments
-- ----------------------------
DROP TABLE IF EXISTS `departments`;
CREATE TABLE `departments`
(
    `department_id`   bigint                                                       NOT NULL AUTO_INCREMENT,
    `department_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
    PRIMARY KEY (`department_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of departments
-- ----------------------------
INSERT INTO `departments`
VALUES (1, 'Dev 1');
INSERT INTO `departments`
VALUES (2, 'Dev 2');
INSERT INTO `departments`
VALUES (3, 'Dev 4');
INSERT INTO `departments`
VALUES (4, 'Dev 5');
INSERT INTO `departments`
VALUES (5, 'Dev9');

-- ----------------------------
-- Table structure for employees
-- ----------------------------
DROP TABLE IF EXISTS `employees`;
CREATE TABLE `employees`
(
    `employee_id`             bigint                                                        NOT NULL AUTO_INCREMENT,
    `employee_birth_date`     date NULL DEFAULT NULL,
    `employee_email`          varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
    `employee_login_id`       varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
    `employee_login_password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
    `employee_name`           varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
    `employee_name_kana`      varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
    `employee_telephone`      varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
    `department_id`           bigint NULL DEFAULT NULL,
    PRIMARY KEY (`employee_id`) USING BTREE,
    INDEX                     `FKgy4qe3dnqrm3ktd76sxp7n4c2`(`department_id` ASC) USING BTREE,
    CONSTRAINT `FKgy4qe3dnqrm3ktd76sxp7n4c2` FOREIGN KEY (`department_id`) REFERENCES `departments` (`department_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of employees
-- ----------------------------
INSERT INTO `employees`
VALUES (1, '1999-01-29', 'la@luvina.net', 'admin',
        '$2a$10$r.XIN4K9vTioiuYQwaTop.UVQ5r5FvrKk2V5Orm9Hc6n4i9Tvjthy', 'Administrator', '	アドミン', '09999999999', 1);
INSERT INTO `employees`
VALUES (2, '1989-03-25', 'la@luvina.net', 'ng2uhuy',
        '$2a$10$r.XIN4K9vTioiuYQwaTop.UVQ5r5FvrKk2V5Orm9Hc6n4i9Tvjthy', 'Ngô Quang Huy', '	ゴー・クアン・フイ', '09999999999',
        1);
INSERT INTO `employees`
VALUES (3, '1990-03-22', 'la@luvina.net', 'nhanvien01',
        '$2a$10$r.XIN4K9vTioiuYQwaTop.UVQ5r5FvrKk2V5Orm9Hc6n4i9Tvjthy', 'Nguyễn Thanh Lam', 'グエン・タン・ラム', '09999999999',
        2);
INSERT INTO `employees`
VALUES (4, '1998-10-12', 'la@luvina.net', 'nhanvien02',
        '$2a$10$r.XIN4K9vTioiuYQwaTop.UVQ5r5FvrKk2V5Orm9Hc6n4i9Tvjthy', 'Lê Thị Linh', 'レ・ティ・リン', '09999999999', 3);
INSERT INTO `employees`
VALUES (5, '1975-08-03', 'la@luvina.net', 'nhanvien03',
        '$2a$10$r.XIN4K9vTioiuYQwaTop.UVQ5r5FvrKk2V5Orm9Hc6n4i9Tvjthy', 'Trương Công Tú', '	トゥルオン・コン・トゥー',
        '09999999999', 4);
INSERT INTO `employees`
VALUES (6, '1989-07-19', 'la@luvina.net', 'nhanvien04',
        '$2a$10$r.XIN4K9vTioiuYQwaTop.UVQ5r5FvrKk2V5Orm9Hc6n4i9Tvjthy', 'Bùi Ngọc Anh', '	ブイ・ゴック・アイン', '09999999999',
        5);

-- ----------------------------
-- Table structure for employees_certifications
-- ----------------------------
DROP TABLE IF EXISTS `employees_certifications`;
CREATE TABLE `employees_certifications`
(
    `employee_certification_id` bigint         NOT NULL AUTO_INCREMENT,
    `end_date`                  date       NOT NULL,
    `score`                     decimal(19, 2) NOT NULL,
    `start_date`                date       NOT NULL,
    `certification_id`          bigint NULL DEFAULT NULL,
    `employee_id`               bigint NULL DEFAULT NULL,
    PRIMARY KEY (`employee_certification_id`) USING BTREE,
    INDEX                       `FK5taokfaae5ekv99mh6ix1st93`(`certification_id` ASC) USING BTREE,
    INDEX                       `FK944b6rar981inw610aooodyu8`(`employee_id` ASC) USING BTREE,
    CONSTRAINT `FK5taokfaae5ekv99mh6ix1st93` FOREIGN KEY (`certification_id`) REFERENCES `certifications` (`certification_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
    CONSTRAINT `FK944b6rar981inw610aooodyu8` FOREIGN KEY (`employee_id`) REFERENCES `employees` (`employee_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of employees_certifications
-- ----------------------------
INSERT INTO `employees_certifications`
VALUES (1, '2024-07-09', 100.00, '2019-06-11', 1, 2);
INSERT INTO `employees_certifications`
VALUES (2, '2020-06-18', 90.00, '2015-07-21', 2, 3);
INSERT INTO `employees_certifications`
VALUES (3, '2023-07-28', 70.00, '2020-01-30', 4, 5);
INSERT INTO `employees_certifications`
VALUES (4, '2021-07-21', 40.00, '2018-07-03', 5, 4);
INSERT INTO `employees_certifications`
VALUES (5, '2024-07-18', 60.00, '2020-06-19', 3, 4);
