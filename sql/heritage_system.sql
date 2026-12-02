-- =============================================================
-- 非遗文化管理系统 数据库初始化脚本
-- 数据库：heritage_system   共 13 张表
-- MySQL 8.0 / 5.7  字符集 utf8mb4
-- =============================================================

DROP DATABASE IF EXISTS heritage_system;
CREATE DATABASE heritage_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE heritage_system;

-- ---------------------------------------------------------------
-- 1. 管理员表 admin
-- ---------------------------------------------------------------
CREATE TABLE admin (
    id          INT          NOT NULL AUTO_INCREMENT COMMENT '管理员ID',
    username    VARCHAR(50)  NOT NULL COMMENT '登录账号',
    password    VARCHAR(100) NOT NULL COMMENT '登录密码(BCrypt)',
    name        VARCHAR(50)  DEFAULT NULL COMMENT '姓名',
    avatar      VARCHAR(255) DEFAULT NULL COMMENT '头像',
    phone       VARCHAR(20)  DEFAULT NULL COMMENT '手机号',
    email       VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    role        VARCHAR(20)  DEFAULT 'admin' COMMENT '角色',
    status      TINYINT      DEFAULT 1 COMMENT '状态 1正常 0禁用',
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_admin_username (username)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- ---------------------------------------------------------------
-- 2. 用户表 user
-- ---------------------------------------------------------------
CREATE TABLE `user` (
    id          INT          NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    username    VARCHAR(50)  NOT NULL COMMENT '登录账号',
    password    VARCHAR(100) NOT NULL COMMENT '登录密码(BCrypt)',
    nickname    VARCHAR(50)  DEFAULT NULL COMMENT '昵称',
    avatar      VARCHAR(255) DEFAULT NULL COMMENT '头像',
    phone       VARCHAR(20)  DEFAULT NULL COMMENT '手机号',
    email       VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    sex         TINYINT      DEFAULT 0 COMMENT '性别 0未知 1男 2女',
    status      TINYINT      DEFAULT 1 COMMENT '状态 1正常 0禁用',
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_user_username (username)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ---------------------------------------------------------------
-- 3. 非遗分类表 category
-- ---------------------------------------------------------------
CREATE TABLE category (
    id          INT          NOT NULL AUTO_INCREMENT COMMENT '分类ID',
    name        VARCHAR(50)  NOT NULL COMMENT '分类名称',
    description VARCHAR(255) DEFAULT NULL COMMENT '分类描述',
    sort        INT          DEFAULT 0 COMMENT '排序(越小越靠前)',
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='非遗分类表';

-- ---------------------------------------------------------------
-- 4. 文化遗产表 heritage
-- ---------------------------------------------------------------
CREATE TABLE heritage (
    id           INT          NOT NULL AUTO_INCREMENT COMMENT '文化遗产ID',
    category_id  INT          NOT NULL COMMENT '分类ID',
    name         VARCHAR(100) NOT NULL COMMENT '名称',
    cover        VARCHAR(255) DEFAULT NULL COMMENT '封面图',
    images       TEXT         COMMENT '图片集(多个用逗号分隔)',
    description  VARCHAR(500) DEFAULT NULL COMMENT '简介',
    content      LONGTEXT     COMMENT '详细介绍(富文本)',
    level        VARCHAR(20)  DEFAULT NULL COMMENT '保护级别(国家级/省级/市级)',
    region       VARCHAR(100) DEFAULT NULL COMMENT '所属地区',
    year         VARCHAR(20)  DEFAULT NULL COMMENT '申报/列入年份',
    views        INT          DEFAULT 0 COMMENT '浏览量',
    status       TINYINT      DEFAULT 1 COMMENT '状态 1上架 0下架',
    create_time  DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_heritage_category (category_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='文化遗产表';

-- ---------------------------------------------------------------
-- 5. 轮播图表 banner
-- ---------------------------------------------------------------
CREATE TABLE banner (
    id          INT          NOT NULL AUTO_INCREMENT COMMENT '轮播图ID',
    heritage_id INT          DEFAULT NULL COMMENT '关联的文化遗产ID',
    title       VARCHAR(100) DEFAULT NULL COMMENT '标题',
    image       VARCHAR(255) NOT NULL COMMENT '图片地址',
    sort        INT          DEFAULT 0 COMMENT '排序(越小越靠前)',
    status      TINYINT      DEFAULT 1 COMMENT '状态 1启用 0停用',
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    KEY idx_banner_heritage (heritage_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='轮播图表';

-- ---------------------------------------------------------------
-- 6. 非遗宣传视频表 video
-- ---------------------------------------------------------------
CREATE TABLE video (
    id          INT          NOT NULL AUTO_INCREMENT COMMENT '视频ID',
    title       VARCHAR(100) NOT NULL COMMENT '视频标题',
    cover       VARCHAR(255) DEFAULT NULL COMMENT '视频封面',
    url         VARCHAR(500) NOT NULL COMMENT '视频地址',
    description VARCHAR(500) DEFAULT NULL COMMENT '视频描述',
    status      TINYINT      DEFAULT 1 COMMENT '状态 1上架 0下架',
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='非遗宣传视频表';

-- ---------------------------------------------------------------
-- 7. 通知公告表 notice
-- ---------------------------------------------------------------
CREATE TABLE notice (
    id          INT          NOT NULL AUTO_INCREMENT COMMENT '公告ID',
    title       VARCHAR(100) NOT NULL COMMENT '公告标题',
    content     LONGTEXT     COMMENT '公告内容',
    cover       VARCHAR(255) DEFAULT NULL COMMENT '封面图',
    status      TINYINT      DEFAULT 1 COMMENT '状态 1发布 0下架',
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='通知公告表';

-- ---------------------------------------------------------------
-- 8. 资讯表 news
-- ---------------------------------------------------------------
CREATE TABLE news (
    id          INT          NOT NULL AUTO_INCREMENT COMMENT '资讯ID',
    title       VARCHAR(100) NOT NULL COMMENT '资讯标题',
    cover       VARCHAR(255) DEFAULT NULL COMMENT '封面图',
    summary     VARCHAR(500) DEFAULT NULL COMMENT '摘要',
    content     LONGTEXT     COMMENT '资讯内容',
    author      VARCHAR(50)  DEFAULT NULL COMMENT '作者/来源',
    views       INT          DEFAULT 0 COMMENT '浏览量',
    status      TINYINT      DEFAULT 1 COMMENT '状态 1发布 0下架',
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='资讯表';

-- ---------------------------------------------------------------
-- 9. 活动表 activity
-- ---------------------------------------------------------------
CREATE TABLE activity (
    id            INT          NOT NULL AUTO_INCREMENT COMMENT '活动ID',
    title         VARCHAR(100) NOT NULL COMMENT '活动标题',
    cover         VARCHAR(255) DEFAULT NULL COMMENT '活动封面图',
    content       LONGTEXT     COMMENT '活动内容',
    start_time    DATETIME     DEFAULT NULL COMMENT '活动开始时间',
    end_time      DATETIME     DEFAULT NULL COMMENT '活动结束时间',
    signup_start  DATETIME     DEFAULT NULL COMMENT '报名开始时间',
    signup_end    DATETIME     DEFAULT NULL COMMENT '报名截止时间',
    location      VARCHAR(200) DEFAULT NULL COMMENT '活动地点',
    capacity      INT          DEFAULT 0 COMMENT '名额上限(0不限)',
    signup_count  INT          DEFAULT 0 COMMENT '已报名人数',
    status        TINYINT      DEFAULT 1 COMMENT '状态 1上架 0下架',
    create_time   DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='活动表';

-- ---------------------------------------------------------------
-- 10. 活动报名表 signup
-- ---------------------------------------------------------------
CREATE TABLE signup (
    id          INT          NOT NULL AUTO_INCREMENT COMMENT '报名ID',
    activity_id INT          NOT NULL COMMENT '活动ID',
    user_id     INT          NOT NULL COMMENT '报名用户ID',
    name        VARCHAR(50)  DEFAULT NULL COMMENT '报名人姓名',
    phone       VARCHAR(20)  DEFAULT NULL COMMENT '联系电话',
    remark      VARCHAR(255) DEFAULT NULL COMMENT '备注',
    status      TINYINT      DEFAULT 0 COMMENT '审核状态 0待审核 1通过 2拒绝',
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '报名时间',
    PRIMARY KEY (id),
    KEY idx_signup_activity (activity_id),
    KEY idx_signup_user (user_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='活动报名表';

-- ---------------------------------------------------------------
-- 11. 收藏表 favorite
-- ---------------------------------------------------------------
CREATE TABLE favorite (
    id          INT      NOT NULL AUTO_INCREMENT COMMENT '收藏ID',
    user_id     INT      NOT NULL COMMENT '用户ID',
    heritage_id INT      NOT NULL COMMENT '文化遗产ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_favorite (user_id, heritage_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='收藏表';

-- ---------------------------------------------------------------
-- 12. 评论表 comment
-- ---------------------------------------------------------------
CREATE TABLE `comment` (
    id          INT      NOT NULL AUTO_INCREMENT COMMENT '评论ID',
    user_id     INT      NOT NULL COMMENT '用户ID',
    heritage_id INT      NOT NULL COMMENT '文化遗产ID',
    content     VARCHAR(1000) NOT NULL COMMENT '评论内容',
    status      TINYINT  DEFAULT 1 COMMENT '状态 1正常 0删除',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '评论时间',
    PRIMARY KEY (id),
    KEY idx_comment_heritage (heritage_id),
    KEY idx_comment_user (user_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='评论表';

-- ---------------------------------------------------------------
-- 13. 意见反馈表 feedback
-- ---------------------------------------------------------------
CREATE TABLE feedback (
    id          INT          NOT NULL AUTO_INCREMENT COMMENT '反馈ID',
    user_id     INT          NOT NULL COMMENT '用户ID',
    content     VARCHAR(1000) NOT NULL COMMENT '反馈内容',
    reply       VARCHAR(1000) DEFAULT NULL COMMENT '管理员回复',
    reply_time  DATETIME     DEFAULT NULL COMMENT '回复时间',
    status      TINYINT      DEFAULT 0 COMMENT '状态 0未回复 1已回复',
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '反馈时间',
    PRIMARY KEY (id),
    KEY idx_feedback_user (user_id)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='意见反馈表';

-- =============================================================
-- 初始数据
-- =============================================================

-- 管理员（账号 admin / 密码 123456，BCrypt 加密）
INSERT INTO admin (username, password, name, role, status) VALUES
('admin', '$2a$10$VLw3VT24v5lBQxmcJBwDVOAMOqZSzEFND3F.4YZaD7LZ/mcuOFxmW', '系统管理员', 'admin', 1);

-- 测试用户（账号 user / 密码 123456，BCrypt 加密）
INSERT INTO `user` (username, password, nickname, sex, status) VALUES
('user', '$2a$10$PBBIA53fSG/zkqpEW2pcWOnwbJFF/W67xj1M9t86VfW1KEq3DoFRa', '演示用户', 1, 1);

-- 非遗十大分类
INSERT INTO category (name, description, sort) VALUES
('民间文学', '口头传统、神话传说、民间故事等', 1),
('传统音乐', '民歌、器乐、民间音乐等', 2),
('传统舞蹈', '民族民间舞蹈', 3),
('传统戏剧', '地方戏曲、傩戏等', 4),
('曲艺', '相声、评书、弹词等', 5),
('传统体育、游艺与杂技', '武术、杂技、棋类等', 6),
('传统美术', '剪纸、刺绣、年画等', 7),
('传统技艺', '陶瓷、织造、酿造等手工技艺', 8),
('传统医药', '中医、民族医药等', 9),
('民俗', '节日、庙会、婚俗等', 10);

-- =============================================================
-- 演示数据（非遗项目 / 资讯 / 视频 / 轮播 / 公告 / 活动 / 评论收藏反馈）
-- 说明：封面、图片、视频地址均为占位路径，联调时可替换为真实文件地址
-- =============================================================

-- 非遗项目（覆盖十大分类，每类 2 项）
INSERT INTO heritage (category_id, name, cover, images, description, content, level, region, year, views, status) VALUES
(1, '牛郎织女传说', '/upload/heritage/niulang.jpg', NULL,
 '中国四大民间爱情传说之一，讲述了牛郎与织女七夕相会的动人故事。',
 '牛郎织女传说与梁山伯与祝英台、孟姜女、白蛇传并称中国四大民间爱情传说，其源头可追溯至先秦，《诗经·小雅·大东》中已有牵牛织女的记载。故事讲述牛郎与织女相爱却被天河阻隔，每年农历七月初七才能在鹊桥相会，寄托了古人对忠贞爱情与美好生活的向往。围绕这一传说形成了七夕节及乞巧、拜织女等丰富民俗活动，是中华民族浪漫主义文学与民俗文化相结合的典范。2006年列入第一批国家级非物质文化遗产名录，在山东、河南、河北等地流传尤为广泛。',
 '国家级', '山东省、河南省、河北省', '2006', 3200, 1),
(1, '白蛇传传说', '/upload/heritage/baishe.jpg', NULL,
 '讲述白娘子与许仙的爱情传说，是江南地区最具代表性的民间文学之一。',
 '白蛇传是中国四大民间爱情传说之一，以杭州西湖为背景，讲述白娘子与许仙相识相爱、历经水漫金山等磨难最终团圆的故事。这一传说成型于宋代，经话本、戏曲、弹词等多种艺术形式的演绎而不断丰富，塑造了白娘子敢爱敢恨、善良坚贞的经典形象。它融合了民间信仰、佛教与道教文化元素，深刻反映了古代民众的爱情观与善恶观。2006年列入第一批国家级非物质文化遗产名录，在浙江、江苏等江南地区流传最广。',
 '国家级', '浙江省、江苏省', '2006', 2800, 1),
(2, '古琴艺术', '/upload/heritage/guqin.jpg', NULL,
 '中国最古老的弹拨乐器之一，历史悠久，被列入人类非物质文化遗产代表作名录。',
 '古琴又称七弦琴，是中国最古老、最具文化内涵的弹拨乐器之一，已有三千余年历史，位居琴棋书画四艺之首。古琴艺术涵盖了独特的减字谱记谱法、丰富的演奏技法以及深邃的琴学理论，其琴曲多寄情山水、抒发怀抱，强调以乐养心、以琴修身。古琴文化与中国士大夫精神紧密相连，是中华礼乐文明的重要载体。2003年列入联合国教科文组织人类非物质文化遗产代表作名录，成为最早入选的中国项目之一。',
 '国家级', '全国', '2003', 5600, 1),
(2, '蒙古族长调民歌', '/upload/heritage/changdiao.jpg', NULL,
 '蒙古族最具代表性的歌唱形式，以悠长舒缓的旋律著称。',
 '蒙古族长调民歌是蒙古族牧民在草原游牧生活中创造的独特歌唱形式，以气息悠长、节奏自由、旋律跌宕起伏而著称。长调的诺古拉装饰音和华彩唱腔，生动再现了辽阔草原的意境与游牧民族的深沉情感，被誉为草原音乐活化石。它既是蒙古族音乐文化的核心，也是草原文明的活态记忆，题材涉及赞颂、思乡、婚礼等生活的方方面面。2005年列入联合国教科文组织人类非物质文化遗产代表作名录。',
 '国家级', '内蒙古自治区', '2006', 2100, 1),
(3, '秧歌', '/upload/heritage/yangge.jpg', NULL,
 '北方地区广泛流传的民间舞蹈，节奏明快、气氛热烈。',
 '秧歌是流行于我国北方广大地区的汉族民间舞蹈，起源于古代农业劳动中的祭祀与庆丰收活动，集歌、舞、戏于一体。秧歌种类繁多，以东北秧歌、陕北秧歌、山东胶州秧歌等最具代表性，动作刚柔并济、热烈欢快，队形变化丰富。秧歌服饰艳丽、锣鼓铿锵，多在春节、庙会等节庆场合表演，具有极强的群众性和娱乐性，是北方民间文化的重要象征。2006年列入第一批国家级非物质文化遗产名录。',
 '国家级', '山东省、陕西省、辽宁省', '2006', 1900, 1),
(3, '傣族孔雀舞', '/upload/heritage/kongque.jpg', NULL,
 '云南傣族最具代表性的民间舞蹈，模仿孔雀姿态，柔美灵动。',
 '孔雀舞是傣族最具代表性的传统民间舞蹈，流传于云南西双版纳及德宏等地。傣族人民视孔雀为吉祥、幸福的象征，舞者通过模仿孔雀饮泉、梳羽、开屏、飞翔等姿态，展现孔雀的优雅与灵动。传统孔雀舞由男性舞者表演，后经整理发展出女子孔雀舞，并逐渐走向舞台。其柔美的舞姿与绚丽的服饰，凝聚了傣族人民的审美理想与宗教信仰。2006年列入第一批国家级非物质文化遗产名录。',
 '国家级', '云南省', '2006', 2400, 1),
(4, '昆曲', '/upload/heritage/kunqu.jpg', NULL,
 '中国最古老的剧种之一，被誉为百戏之祖，被列入人类非物质文化遗产代表作名录。',
 '昆曲发源于江苏昆山，迄今已有六百余年历史，是中国现存最古老的剧种之一，被誉为百戏之祖。昆曲唱腔婉转细腻、一唱三叹，表演载歌载舞、程式严谨，水磨腔与写意化的舞台风格极富东方美学韵味。它对中国京剧、川剧等众多剧种的形成与发展产生了深远影响，是中国传统戏剧艺术的巅峰。2001年被联合国教科文组织列为首批人类口头和非物质遗产代表作。',
 '国家级', '江苏省', '2001', 8900, 1),
(4, '京剧', '/upload/heritage/jingju.jpg', NULL,
 '中国国粹，集唱、念、做、打于一体的综合性戏曲艺术。',
 '京剧形成于清代，融合了徽剧、汉调及昆曲等地方戏曲之长，是中国影响最大的戏曲剧种，有国粹之称。京剧以生、旦、净、丑四大行当为基本体制，表演讲究唱念做打四功与手眼身法步五法，脸谱与服饰极具装饰美感。其唱腔以西皮、二黄为主，程式化表演与虚拟化舞台构成独特的艺术体系。2010年列入联合国教科文组织人类非物质文化遗产代表作名录。',
 '国家级', '全国', '2006', 12000, 1),
(5, '相声', '/upload/heritage/xiangsheng.jpg', NULL,
 '以说、学、逗、唱为主要艺术手段的曲艺形式，深受群众喜爱。',
 '相声是以说、学、逗、唱为主要艺术手段的传统曲艺形式，起源于华北地区，清末民初走向成熟。相声讲究说学逗唱四门功课，按表演人数分为单口、对口、群口等形式，包袱抖落是其核心喜剧技巧。它以幽默讽刺见长，语言生动鲜活、贴近生活，是最具群众基础的曲艺品种之一，在京津地区尤为兴盛。2008年列入第二批国家级非物质文化遗产名录。',
 '国家级', '北京市、天津市', '2008', 15000, 1),
(5, '苏州评弹', '/upload/heritage/pingtan.jpg', NULL,
 '苏州评话与弹词的总称，吴侬软语，说唱结合。',
 '苏州评弹是苏州评话与苏州弹词的合称，是用苏州方言说唱的传统曲艺形式，盛行于江南水乡。评话只说不唱，多讲长篇历史故事；弹词有说有唱，以三弦、琵琶伴奏，唱腔委婉缠绵。评弹讲究说表细腻、噱头风趣，吴侬软语极具江南韵味，被誉为中国最美的声音之一。2006年列入第一批国家级非物质文化遗产名录。',
 '国家级', '江苏省', '2006', 1800, 1),
(6, '太极拳', '/upload/heritage/taiji.jpg', NULL,
 '中国传统拳术，刚柔并济，兼具健身与哲学内涵。',
 '太极拳是中华武术的重要拳种，以中国传统哲学中的阴阳辨证理念为核心，讲究以柔克刚、以静制动。太极拳动作柔和缓慢、连绵不断，强调内外兼修、意气相合，兼具强身健体、修身养性与技击防身之功效。其流派众多，以陈式、杨式、吴式、武式、孙式等最为著名，习练者遍布世界各地。2020年列入联合国教科文组织人类非物质文化遗产代表作名录。',
 '国家级', '河南省、河北省', '2006', 9800, 1),
(6, '吴桥杂技', '/upload/heritage/zaaji.jpg', NULL,
 '河北吴桥是中国杂技之乡，杂技技艺高超、种类丰富。',
 '吴桥杂技源远流长，河北吴桥素有杂技之乡之美誉，当地杂技技艺世代相传、种类繁多。吴桥杂技涵盖马戏、魔术、柔术、蹬技、顶技等多种门类，以高难度的形体技巧和惊险奇绝的表演著称。吴桥人走南闯北、四海为家，将杂技传播到全国各地乃至世界，成为中国杂技的一张名片。2006年列入第一批国家级非物质文化遗产名录。',
 '国家级', '河北省', '2006', 1500, 1),
(7, '中国剪纸', '/upload/heritage/jianzhi.jpg', NULL,
 '以剪刀或刻刀在纸上镂空的艺术，民间美术的典型代表。',
 '剪纸是中国最普及的民间传统艺术之一，以剪刀或刻刀在纸上镂空成图，已有上千年历史。剪纸题材丰富，涵盖花鸟鱼虫、人物故事、吉祥图案等，技法上分为阳刻、阴刻、剪刻结合等，风格因地域而异。它广泛应用于春节窗花、婚嫁喜花、丧葬纸扎等民俗活动，寄托着人们纳福迎祥的美好愿望。2009年列入联合国教科文组织人类非物质文化遗产代表作名录。',
 '国家级', '全国', '2006', 7300, 1),
(7, '苏绣', '/upload/heritage/suxiu.jpg', NULL,
 '中国四大名绣之一，以精细雅洁、色彩清丽著称。',
 '苏绣发源于苏州，是中国四大名绣之一，以精细雅洁、色彩清丽而闻名。苏绣讲究针脚细密、绣面平整洁净，针法多达四十余种，尤以双面绣、乱针绣最具特色。苏绣题材以山水、花鸟、人物为主，作品既可入画般细腻传神，又具浮雕般的立体质感，是江南刺绣艺术的杰出代表。2006年列入第一批国家级非物质文化遗产名录。',
 '国家级', '江苏省', '2006', 2600, 1),
(8, '景德镇手工制瓷技艺', '/upload/heritage/jingdezhen.jpg', NULL,
 '江西景德镇千年窑火不断，制瓷技艺精湛，享誉世界。',
 '景德镇制瓷历史悠久，自宋代以来窑火千年不熄，是中国乃至世界闻名的瓷都。景德镇瓷以高岭土为原料，经淘洗、制坯、上釉、烧成等数十道工序精制而成，产品以白如玉、明如镜、薄如纸、声如磬著称。其青花、粉彩、玲珑、颜色釉四大传统名瓷享誉海内外。2006年景德镇手工制瓷技艺列入第一批国家级非物质文化遗产名录。',
 '国家级', '江西省', '2006', 4200, 1),
(8, '宜兴紫砂陶制作技艺', '/upload/heritage/zisha.jpg', NULL,
 '江苏宜兴紫砂壶制作技艺，集实用与艺术于一体。',
 '宜兴紫砂陶制作技艺以江苏宜兴特有的紫砂泥料和全手工拍打成型工艺著称，尤以紫砂壶闻名天下。紫砂壶器形古朴典雅、质地温润，泡茶不走味、贮茶不变色，兼具实用与观赏价值。宜兴紫砂制作讲究泥片镶接、拍打成型的独门技艺，历代名家辈出，将实用器物升华为艺术珍品。2006年列入第一批国家级非物质文化遗产名录。',
 '国家级', '江苏省', '2006', 3100, 1),
(9, '中医针灸', '/upload/heritage/zhenjiu.jpg', NULL,
 '以针刺与艾灸治疗疾病的中医传统疗法，影响遍及世界。',
 '针灸是中医的重要组成部分，是以针刺穴位和艾灸为主要手段防治疾病的传统疗法，已有数千年历史。针灸以经络腧穴理论为基础，通过刺激特定穴位调节人体气血运行，具有适应症广、疗效显著、副作用小等特点。针灸早已走出国门，在全世界一百多个国家和地区得到广泛应用。2010年列入联合国教科文组织人类非物质文化遗产代表作名录。',
 '国家级', '全国', '2010', 11000, 1),
(9, '藏医药', '/upload/heritage/zangyao.jpg', NULL,
 '藏族传统医学体系，融合高原独特医药经验。',
 '藏医药是藏族人民在青藏高原长期生产生活实践中形成的传统医学体系，具有鲜明的地域与民族特色。藏医药以《四部医典》为经典，形成了独特的隆、赤巴、培根三因学说和尿诊等诊疗方法，对高原疾病具有独特疗效。其药材多取自高原，炮制工艺考究，并与中医学、古印度医学等交流融合。2006年列入第一批国家级非物质文化遗产名录。',
 '国家级', '西藏自治区', '2006', 1600, 1),
(10, '春节', '/upload/heritage/chunjie.jpg', NULL,
 '中华民族最隆重、最盛大的传统节日，蕴含着丰富的民俗文化。',
 '春节是中华民族最隆重、最盛大的传统节日，俗称过年，已有数千年历史。春节期间，人们贴春联、放鞭炮、吃年夜饭、守岁、拜年，并有舞龙舞狮、逛庙会等丰富民俗活动。春节承载着辞旧迎新、阖家团圆、祈福纳祥的深厚文化内涵，是中华民族凝聚力与文化认同的重要象征。2006年列入第一批国家级非物质文化遗产名录，2024年列入联合国教科文组织人类非物质文化遗产代表作名录。',
 '国家级', '全国', '2006', 20000, 1),
(10, '端午节', '/upload/heritage/duanwu.jpg', NULL,
 '以纪念屈原为核心的中华传统节日，有赛龙舟、吃粽子等习俗。',
 '端午节为农历五月初五，是中国四大传统节日之一，起源与纪念爱国诗人屈原密切相关。端午节有赛龙舟、吃粽子、挂艾草、佩香囊、饮雄黄酒等丰富习俗，兼具祈福禳灾与纪念先贤的双重内涵。2009年列入联合国教科文组织人类非物质文化遗产代表作名录，成为中国首个入选该名录的传统节日。',
 '国家级', '全国', '2006', 6800, 1);

-- 轮播图（关联非遗项目）
INSERT INTO banner (heritage_id, title, image, sort, status) VALUES
(8, '京剧——国粹之美', '/upload/heritage/jingju.jpg', 1, 1),
(17, '中医针灸——千年智慧', '/upload/heritage/zhenjiu.jpg', 2, 1),
(7, '昆曲——百戏之祖', '/upload/heritage/kunqu.jpg', 3, 1);

-- 宣传视频
INSERT INTO video (title, cover, url, description, status) VALUES
('黄梅戏《天仙配》选段', '/upload/heritage/kunqu.jpg', 'https://upload.wikimedia.org/wikipedia/commons/transcoded/4/4f/Fairy_Couple_%E5%A4%AB%E5%A6%BB%E5%8F%8C%E5%8F%8C%E6%8A%8A%E5%AE%B6%E8%BF%98.ogv/Fairy_Couple_%E5%A4%AB%E5%A6%BB%E5%8F%8C%E5%8F%8C%E6%8A%8A%E5%AE%B6%E8%BF%98.ogv.240p.vp9.webm', '经典黄梅戏《天仙配》唱段「夫妻双双把家还」欣赏', 1),
('中国书法·研墨演示', '/upload/heritage/shufa.jpg', 'https://upload.wikimedia.org/wikipedia/commons/d/de/Ink_grinding.webmhd.webm', '中国传统书法研墨技艺演示', 1),
('太极拳教学演示', '/upload/heritage/taiji.jpg', 'https://upload.wikimedia.org/wikipedia/commons/9/9d/Tai_Chi_Arround_the_World_%28Cap_4%29_Funchal.webm', '二十四式太极拳动作分解教学', 1);

-- 通知公告
INSERT INTO notice (title, content, cover, status) VALUES
('关于举办非遗文化体验日活动的通知', '为弘扬中华优秀传统文化，我馆将于近期举办非遗文化体验日活动，欢迎广大市民踊跃报名参加。', '/upload/notice/1.jpg', 1),
('非遗文化管理系统上线试运行公告', '非遗文化管理系统已上线试运行，欢迎提出宝贵意见。', '/upload/notice/2.jpg', 1);

-- 资讯
INSERT INTO news (title, cover, summary, content, author, views, status) VALUES
('新一批国家级非遗代表性项目公布', '/upload/news/1.jpg', '文化和旅游部公布新一批国家级非物质文化遗产代表性项目名录。',
 '近日，文化和旅游部公布了新一批国家级非物质文化遗产代表性项目名录，进一步充实了我国非遗保护体系。', '文化部网站', 1200, 1),
('非遗进校园活动顺利开展', '/upload/news/2.jpg', '多所中小学开展非遗进校园活动，让学生近距离感受传统文化魅力。',
 '通过邀请非遗传承人走进校园授课，激发青少年对传统文化的兴趣，推动非遗传承与教育融合。', '本站', 860, 1),
('传统技艺传承人培训班开班', '/upload/news/3.jpg', '传统技艺传承人培训班正式开班，助力技艺传承与创新。',
 '培训班邀请多位国家级传承人授课，围绕技艺传承、产品创新、市场推广等主题展开教学。', '本站', 540, 1),
('数字化助力非遗保护与传承', '/upload/news/4.jpg', '数字技术为非遗保护传承注入新动能。',
 '通过数字化采集、展示与传播，让更多非遗项目走出深闺、走进大众生活。', '本站', 980, 1);

-- 活动
INSERT INTO activity (title, cover, content, start_time, end_time, signup_start, signup_end, location, capacity, signup_count, status) VALUES
('非遗文化体验日', '/upload/activity/1.jpg', '现场体验剪纸、泥塑、刺绣等多项非遗技艺，并有传承人现场指导。',
 '2026-12-06 09:00:00', '2026-12-06 17:00:00', '2026-11-28 00:00:00', '2026-12-05 23:59:59', '市文化馆一楼展厅', 100, 1, 1),
('传统剪纸手工课堂', '/upload/activity/2.jpg', '由剪纸传承人授课，学习基础剪纸技法，完成个人作品。',
 '2026-12-13 14:00:00', '2026-12-13 16:00:00', '2026-12-01 00:00:00', '2026-12-12 23:59:59', '市文化馆三楼活动室', 30, 0, 1);

-- 活动报名（演示用户报名第一个活动，待审核）
INSERT INTO signup (activity_id, user_id, name, phone, remark, status) VALUES
(1, 1, '演示用户', '13800000000', '第一次参加，期待！', 0);

-- 评论
INSERT INTO `comment` (user_id, heritage_id, content, status) VALUES
(1, 8, '京剧太精彩了，从小就喜欢！', 1),
(1, 13, '剪纸艺术非常精美，想报名学习！', 1);

-- 收藏
INSERT INTO favorite (user_id, heritage_id) VALUES
(1, 8),
(1, 17);

-- 意见反馈（已回复）
INSERT INTO feedback (user_id, content, reply, reply_time, status) VALUES
(1, '希望增加更多本地的非遗项目介绍。', '感谢反馈，我们会持续补充内容。', '2026-11-25 10:00:00', 1);
