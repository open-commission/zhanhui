-- =====================================================
-- 展会管理系统 - MySQL 数据库初始化脚本
-- 包含：创建数据库、建表、初始数据
-- =====================================================

-- 创建数据库
DROP DATABASE IF EXISTS zhanhui;
CREATE DATABASE zhanhui DEFAULT CHARSET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE zhanhui;

-- =====================================================
-- 一、建表语句
-- =====================================================

-- 用户表
DROP TABLE IF EXISTS notifications;
DROP TABLE IF EXISTS announcements;
DROP TABLE IF EXISTS tickets;
DROP TABLE IF EXISTS reviews;
DROP TABLE IF EXISTS feedbacks;
DROP TABLE IF EXISTS favorites;
DROP TABLE IF EXISTS appointments;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS applications;
DROP TABLE IF EXISTS booths;
DROP TABLE IF EXISTS exhibitions;
DROP TABLE IF EXISTS user_profile;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码 (明文)',
    email VARCHAR(100) COMMENT '邮箱',
    phone VARCHAR(20) COMMENT '手机号',
    avatar VARCHAR(255) COMMENT '头像 URL',
    role ENUM('ADMIN', 'EXHIBITOR', 'CUSTOMER') NOT NULL COMMENT '角色：管理员/参展商/客户',
    status ENUM('ACTIVE', 'DISABLED') DEFAULT 'ACTIVE' COMMENT '状态：激活/禁用',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 个人信息表
CREATE TABLE user_profile (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL COMMENT '用户 ID',
    real_name VARCHAR(50) COMMENT '真实姓名',
    company_name VARCHAR(100) COMMENT '公司名称',
    company_logo VARCHAR(255) COMMENT '公司 Logo URL',
    slogan VARCHAR(200) COMMENT '口号',
    description TEXT COMMENT '个人描述',
    interests VARCHAR(255) COMMENT '兴趣爱好',
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='个人信息表';

-- 展会表
CREATE TABLE exhibitions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL COMMENT '展会名称',
    theme VARCHAR(100) COMMENT '主题',
    description TEXT COMMENT '描述',
    start_date DATE NOT NULL COMMENT '开始日期',
    end_date DATE NOT NULL COMMENT '结束日期',
    location VARCHAR(255) COMMENT '举办地点',
    address VARCHAR(255) COMMENT '详细地址',
    latitude DOUBLE COMMENT '纬度',
    longitude DOUBLE COMMENT '经度',
    scale VARCHAR(50) COMMENT '规模',
    status ENUM('UPCOMING', 'ONGOING', 'ENDED') DEFAULT 'UPCOMING' COMMENT '状态：即将开始/进行中/已结束',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='展会表';

-- 展位表
CREATE TABLE booths (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    exhibition_id BIGINT NOT NULL COMMENT '展会 ID',
    booth_number VARCHAR(20) NOT NULL COMMENT '展位号',
    area DOUBLE NOT NULL COMMENT '面积 (平方米)',
    region VARCHAR(50) COMMENT '区域',
    floor_plan VARCHAR(255) COMMENT '平面图 URL',
    status ENUM('AVAILABLE', 'LOCKED', 'RENTED') DEFAULT 'AVAILABLE' COMMENT '状态：可用/锁定/已租出',
    price DECIMAL(10, 2) COMMENT '价格',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (exhibition_id) REFERENCES exhibitions(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='展位表';

-- 参展申请表
CREATE TABLE applications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    exhibition_id BIGINT NOT NULL COMMENT '展会 ID',
    exhibitor_id BIGINT NOT NULL COMMENT '参展商 ID',
    booth_id BIGINT COMMENT '展位 ID',
    company_name VARCHAR(100) COMMENT '公司名称',
    business_license VARCHAR(255) COMMENT '营业执照 URL',
    introduction TEXT COMMENT '公司介绍',
    status ENUM('PENDING', 'APPROVED', 'REJECTED', 'CANCELLED') DEFAULT 'PENDING' COMMENT '状态：待审核/已通过/已拒绝/已取消',
    feedback TEXT COMMENT '审核反馈',
    applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '申请时间',
    reviewed_at TIMESTAMP NULL DEFAULT NULL COMMENT '审核时间',
    reviewed_by BIGINT COMMENT '审核人 ID',
    FOREIGN KEY (exhibition_id) REFERENCES exhibitions(id) ON DELETE CASCADE,
    FOREIGN KEY (exhibitor_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (booth_id) REFERENCES booths(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='参展申请表';

-- 展品表
CREATE TABLE products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    exhibitor_id BIGINT NOT NULL COMMENT '参展商 ID',
    exhibition_id BIGINT COMMENT '展会 ID',
    name VARCHAR(100) NOT NULL COMMENT '展品名称',
    description TEXT COMMENT '描述',
    images VARCHAR(500) COMMENT '图片 URL 列表 (逗号分隔)',
    category VARCHAR(50) COMMENT '分类',
    status ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE' COMMENT '状态：展示中/未展示',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (exhibitor_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (exhibition_id) REFERENCES exhibitions(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='展品表';

-- 预约表
CREATE TABLE appointments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id BIGINT NOT NULL COMMENT '客户 ID',
    exhibitor_id BIGINT NOT NULL COMMENT '参展商 ID',
    exhibition_id BIGINT COMMENT '展会 ID',
    appointment_time DATETIME NOT NULL COMMENT '预约时间',
    purpose TEXT COMMENT '预约目的',
    status ENUM('PENDING', 'CONFIRMED', 'REJECTED', 'COMPLETED') DEFAULT 'PENDING' COMMENT '状态：待确认/已确认/已拒绝/已完成',
    feedback TEXT COMMENT '反馈',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (customer_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (exhibitor_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (exhibition_id) REFERENCES exhibitions(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预约表';

-- 收藏表
CREATE TABLE favorites (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id BIGINT NOT NULL COMMENT '客户 ID',
    exhibitor_id BIGINT COMMENT '参展商 ID',
    product_id BIGINT COMMENT '展品 ID',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
    FOREIGN KEY (customer_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (exhibitor_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='收藏表';

-- 留言反馈表
CREATE TABLE feedbacks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL COMMENT '用户 ID',
    type ENUM('SUGGESTION', 'COMPLAINT', 'PRAISE') DEFAULT 'SUGGESTION' COMMENT '类型：建议/投诉/表扬',
    content TEXT NOT NULL COMMENT '内容',
    status ENUM('PENDING', 'PROCESSED', 'REPLIED') DEFAULT 'PENDING' COMMENT '状态：待处理/已处理/已回复',
    reply TEXT COMMENT '回复内容',
    replied_at TIMESTAMP NULL DEFAULT NULL COMMENT '回复时间',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='留言反馈表';

-- 评价表
CREATE TABLE reviews (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id BIGINT NOT NULL COMMENT '客户 ID',
    exhibitor_id BIGINT COMMENT '参展商 ID',
    exhibition_id BIGINT COMMENT '展会 ID',
    rating INT,
    comment TEXT COMMENT '评价内容',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (customer_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (exhibitor_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (exhibition_id) REFERENCES exhibitions(id) ON DELETE CASCADE,
    CONSTRAINT chk_rating CHECK (rating >= 1 AND rating <= 5)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评价表';

-- 门票表
CREATE TABLE tickets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id BIGINT NOT NULL COMMENT '客户 ID',
    exhibition_id BIGINT NOT NULL COMMENT '展会 ID',
    ticket_number VARCHAR(50) UNIQUE NOT NULL COMMENT '票号',
    qr_code VARCHAR(255) COMMENT '二维码 URL',
    status ENUM('UNUSED', 'USED', 'EXPIRED') DEFAULT 'UNUSED' COMMENT '状态：未使用/已使用/已过期',
    issued_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '发放时间',
    used_at TIMESTAMP NULL DEFAULT NULL COMMENT '使用时间',
    FOREIGN KEY (customer_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (exhibition_id) REFERENCES exhibitions(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='门票表';

-- 公告表
CREATE TABLE announcements (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL COMMENT '标题',
    content TEXT NOT NULL COMMENT '内容',
    author_id BIGINT COMMENT '作者 ID',
    published_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
    FOREIGN KEY (author_id) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公告表';

-- 消息通知表
CREATE TABLE notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL COMMENT '用户 ID',
    title VARCHAR(100) NOT NULL COMMENT '标题',
    content TEXT NOT NULL COMMENT '内容',
    type ENUM('SYSTEM', 'APPLICATION', 'APPOINTMENT', 'ORDER') DEFAULT 'SYSTEM' COMMENT '类型：系统/申请/预约/订单',
    is_read TINYINT(1) DEFAULT 0 COMMENT '是否已读 (0:否 1:是)',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='消息通知表';

-- =====================================================
-- 二、初始数据
-- =====================================================

-- 用户数据 (密码为明文)
INSERT INTO users (username, password, email, phone, role, status) VALUES
('admin', 'admin123', 'admin@zhanhui.com', '13800138000', 'ADMIN', 'ACTIVE'),
('exhibitor1', 'exhibitor123', 'exhibitor1@company.com', '13900139000', 'EXHIBITOR', 'ACTIVE'),
('customer1', 'customer123', 'customer1@email.com', '13700137000', 'CUSTOMER', 'ACTIVE');

-- 个人信息数据
INSERT INTO user_profile (user_id, real_name, company_name, slogan, description) VALUES
(1, '系统管理员', '展会管理平台', '专业的展会管理服务', '系统超级管理员，负责平台整体运营管理'),
(2, '张经理', '科技创新有限公司', '创新引领未来', '专注于高科技产品研发与展示，致力于为客户提供优质的智能产品'),
(3, '李先生', NULL, NULL, '展会爱好者，经常参观各类展览活动');

-- 展会数据
INSERT INTO exhibitions (name, theme, description, start_date, end_date, location, address, latitude, longitude, scale, status) VALUES
('2026 国际科技博览会', '科技创新', '展示最新科技成果和创新产品，涵盖人工智能、物联网、5G 通信等前沿技术领域', '2026-04-15', '2026-04-20', '北京国际会议中心', '北京市朝阳区北辰东路 8 号', 39.9925, 116.3972, '大型', 'UPCOMING'),
('2026 春季艺术展', '艺术文化', '汇聚国内外知名艺术家作品，包括油画、雕塑、摄影等多种艺术形式', '2026-05-01', '2026-05-10', '上海世博展览馆', '上海市浦东新区国展路 1099 号', 31.1689, 121.4972, '中型', 'UPCOMING'),
('2026 医疗器械展览会', '医疗健康', '专业医疗器械和设备展示，包括诊断设备、治疗设备、康复器材等', '2026-06-10', '2026-06-15', '广州琶洲会展中心', '广州市海珠区阅江中路 380 号', 23.0969, 113.3569, '大型', 'UPCOMING');

-- 展位数据
INSERT INTO booths (exhibition_id, booth_number, area, region, status, price) VALUES
(1, 'A001', 36.0, 'A 区', 'AVAILABLE', 5000.00),
(1, 'A002', 36.0, 'A 区', 'AVAILABLE', 5000.00),
(1, 'A003', 48.0, 'A 区', 'RENTED', 6500.00),
(1, 'B001', 24.0, 'B 区', 'AVAILABLE', 3500.00),
(1, 'B002', 24.0, 'B 区', 'LOCKED', 3500.00),
(2, 'C001', 30.0, 'C 区', 'AVAILABLE', 4000.00),
(2, 'C002', 30.0, 'C 区', 'AVAILABLE', 4000.00),
(3, 'D001', 50.0, 'D 区', 'AVAILABLE', 7000.00),
(3, 'D002', 50.0, 'D 区', 'RENTED', 7000.00);

-- 展品数据
INSERT INTO products (exhibitor_id, exhibition_id, name, description, category, status) VALUES
(2, 1, '智能机器人 X1', '最新一代家用智能服务机器人，支持语音交互、人脸识别、自动导航等功能', '智能硬件', 'ACTIVE'),
(2, 1, 'VR 眼镜 Pro', '沉浸式虚拟现实体验设备，4K 分辨率，120Hz 刷新率，带来极致视觉体验', '智能硬件', 'ACTIVE'),
(2, 1, '物联网网关', '智能家居控制中心设备，支持 Zigbee、Z-Wave、WiFi 等多种协议', '物联网', 'ACTIVE');

-- 公告数据
INSERT INTO announcements (title, content, author_id) VALUES
('2026 国际科技博览会开始招商', '本届科博会将于 2026 年 4 月 15 日在北京举行，现开始接受展位预订。早鸟优惠进行中，欢迎咨询！', 1),
('春季艺术展参观须知', '请携带有效身份证件入场，禁止携带危险品。开放时间：9:00-17:00，周一闭馆。', 1),
('系统维护通知', '系统将于本周日凌晨 2 点进行例行维护，预计维护时间 2 小时，请提前保存数据，给您带来不便敬请谅解。', 1);

-- 参展申请数据（入住审批）
INSERT INTO applications (exhibition_id, exhibitor_id, booth_id, company_name, business_license, introduction, status, feedback) VALUES
(1, 2, 3, '科技创新有限公司', 'license_001.jpg', '本公司专注于高科技产品研发，拥有多项专利技术，致力于为客户提供智能解决方案', 'APPROVED', '审核通过，请按时参展'),
(1, 2, NULL, '智能设备公司', 'license_002.jpg', '专业从事智能家居设备研发与销售，产品远销海外', 'PENDING', NULL),
(2, 2, NULL, '艺术工作室', 'license_003.jpg', '独立艺术创作工作室，作品多次在国内外展览中获奖', 'PENDING', NULL),
(3, 2, 9, '医疗科技公司', 'license_004.jpg', '专注于医疗器械研发生产，拥有多项医疗器械注册证', 'APPROVED', '审核通过，请准备相关资质材料');

-- 预约数据
INSERT INTO appointments (customer_id, exhibitor_id, exhibition_id, appointment_time, purpose, status, feedback) VALUES
(3, 2, 1, '2026-04-16 10:00:00', '洽谈智能机器人采购合作', 'CONFIRMED', '已确认，请准时到达展位'),
(3, 2, 1, '2026-04-17 14:00:00', '了解 VR 设备技术参数', 'PENDING', NULL),
(3, 2, 2, '2026-05-02 11:00:00', '艺术品收藏咨询', 'CONFIRMED', '欢迎参观交流'),
(3, 2, 3, '2026-06-11 09:30:00', '医疗器械采购洽谈', 'PENDING', NULL);

-- 票务数据
INSERT INTO tickets (customer_id, exhibition_id, ticket_number, qr_code, status) VALUES
(3, 1, 'T20260314100001ABCD', 'T20260314100001ABCD', 'UNUSED'),
(3, 1, 'T20260314100002EFGH', 'T20260314100002EFGH', 'USED'),
(3, 2, 'T20260314100003IJKL', 'T20260314100003IJKL', 'UNUSED'),
(3, 3, 'T20260314100004MNOP', 'T20260314100004MNOP', 'UNUSED'),
(3, 1, 'T20260314100005QRST', 'T20260314100005QRST', 'EXPIRED');

-- 留言反馈数据
INSERT INTO feedbacks (user_id, type, content, status, reply) VALUES
(3, 'SUGGESTION', '建议增加线上展览功能，方便无法到场的观众参观', 'PROCESSED', '感谢您的建议，我们会考虑在下一届展会中增加线上展览功能'),
(3, 'PRAISE', '本次展会组织得很好，展品丰富，收获很大', 'REPLIED', '感谢您的认可，我们会继续努力提供更好的服务'),
(3, 'COMPLAINT', '现场指引标识不够清晰，找了很久才找到展位', 'PENDING', NULL),
(3, 'SUGGESTION', '希望能提供多语言导览服务', 'PENDING', NULL);

-- 消息通知数据
INSERT INTO notifications (user_id, title, content, type, is_read) VALUES
(2, '参展申请审核通过', '您的参展申请已通过审核，请按时准备参展事宜', 'APPLICATION', 1),
(2, '新的预约请求', '您收到一个新的预约请求，请及时处理', 'APPOINTMENT', 0),
(3, '门票购买成功', '您的门票已购买成功，请保存好二维码', 'SYSTEM', 1),
(2, '展位预订确认', '您预订的展位已确认，请按时缴纳费用', 'APPLICATION', 0);

-- =====================================================
-- 脚本结束
-- =====================================================
