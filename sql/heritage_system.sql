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
    password    VARCHAR(100) NOT NULL COMMENT '登录密码(MD5)',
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
    password    VARCHAR(100) NOT NULL COMMENT '登录密码(MD5)',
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

-- 管理员（账号 admin / 密码 123456，MD5加密）
INSERT INTO admin (username, password, name, role, status) VALUES
('admin', 'e10adc3949ba59abbe56e057f20f883e', '系统管理员', 'admin', 1);

-- 测试用户（账号 user / 密码 123456）
INSERT INTO `user` (username, password, nickname, sex, status) VALUES
('user', 'e10adc3949ba59abbe56e057f20f883e', '演示用户', 1, 1);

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
 '牛郎织女传说是流传最广的中国民间传说之一，最早见于《诗经》，经长期口头传承演化为完整的爱情故事。故事以七夕为载体，寄托了人们对忠贞爱情的向往，衍生出乞巧等丰富民俗。2006年列入第一批国家级非物质文化遗产名录。',
 '国家级', '山东省、河南省、河北省', '2006', 3200, 1),
(1, '白蛇传传说', '/upload/heritage/baishe.jpg', NULL,
 '讲述白娘子与许仙的爱情传说，是江南地区最具代表性的民间文学之一。',
 '白蛇传传说以杭州西湖为背景，讲述白娘子与许仙相识相爱、历经磨难的故事，融合了民间信仰、戏曲与民俗，是中华民族民间文学的瑰宝，流传地域以浙江、江苏为中心。',
 '国家级', '浙江省、江苏省', '2006', 2800, 1),
(2, '古琴艺术', '/upload/heritage/guqin.jpg', NULL,
 '中国最古老的弹拨乐器之一，历史悠久，被列入人类非物质文化遗产代表作名录。',
 '古琴又称七弦琴，已有三千余年历史，是中华礼乐文化的重要载体。古琴艺术蕴含独特的记谱法、演奏技法与审美理念，2003年列入联合国教科文组织人类非物质文化遗产代表作名录。',
 '国家级', '全国', '2003', 5600, 1),
(2, '蒙古族长调民歌', '/upload/heritage/changdiao.jpg', NULL,
 '蒙古族最具代表性的歌唱形式，以悠长舒缓的旋律著称。',
 '长调民歌是蒙古族牧民在草原生活中创造的歌唱形式，旋律悠长、节奏自由，善于表达辽阔草原的意境，2005年列入人类非物质文化遗产代表作名录。',
 '国家级', '内蒙古自治区', '2006', 2100, 1),
(3, '秧歌', '/upload/heritage/yangge.jpg', NULL,
 '北方地区广泛流传的民间舞蹈，节奏明快、气氛热烈。',
 '秧歌是流行于我国北方广大地区的民间舞蹈形式，种类繁多，以山东、陕北、东北秧歌最具代表性。秧歌动作刚柔并济、队形变化丰富，常在节庆中表演，极具群众基础。',
 '国家级', '山东省、陕西省、辽宁省', '2006', 1900, 1),
(3, '傣族孔雀舞', '/upload/heritage/kongque.jpg', NULL,
 '云南傣族最具代表性的民间舞蹈，模仿孔雀姿态，柔美灵动。',
 '孔雀舞是傣族传统民间舞蹈，舞者模仿孔雀饮泉、开屏、飞翔等姿态，动作柔美、姿态优雅，是傣族人民审美与信仰的集中体现，广泛流传于云南西双版纳等地。',
 '国家级', '云南省', '2006', 2400, 1),
(4, '昆曲', '/upload/heritage/kunqu.jpg', NULL,
 '中国最古老的剧种之一，被誉为百戏之祖，被列入人类非物质文化遗产代表作名录。',
 '昆曲发源于江苏昆山，唱腔婉转细腻、表演载歌载舞，是中国传统戏剧艺术的典范。2001年列入联合国教科文组织人类非物质文化遗产代表作名录，对京剧等众多剧种产生了深远影响。',
 '国家级', '江苏省', '2001', 8900, 1),
(4, '京剧', '/upload/heritage/jingju.jpg', NULL,
 '中国国粹，集唱、念、做、打于一体的综合性戏曲艺术。',
 '京剧形成于清代，融合徽剧、汉调等地方戏曲之长，形成生、旦、净、丑行当体系，表演程式化、唱腔优美，是中国影响最大的戏曲剧种，2010年列入人类非物质文化遗产代表作名录。',
 '国家级', '全国', '2006', 12000, 1),
(5, '相声', '/upload/heritage/xiangsheng.jpg', NULL,
 '以说、学、逗、唱为主要艺术手段的曲艺形式，深受群众喜爱。',
 '相声起源于华北地区，以幽默讽刺见长，讲究说学逗唱四门功课，有单口、对口、群口等形式，是最具群众基础的曲艺形式之一，广泛流传于京津及全国各地。',
 '国家级', '北京市、天津市', '2008', 15000, 1),
(5, '苏州评弹', '/upload/heritage/pingtan.jpg', NULL,
 '苏州评话与弹词的总称，吴侬软语，说唱结合。',
 '苏州评弹是苏州评话和苏州弹词的合称，用苏州方言说唱，唱腔细腻婉转，是江南水乡文化的典型代表，广泛流传于江浙沪地区。',
 '国家级', '江苏省', '2006', 1800, 1),
(6, '太极拳', '/upload/heritage/taiji.jpg', NULL,
 '中国传统拳术，刚柔并济，兼具健身与哲学内涵。',
 '太极拳是中华武术的重要拳种，以阴阳辨证理念为核心，动作柔和缓慢、内外兼修，兼具强身健体与传统文化内涵，2020年列入人类非物质文化遗产代表作名录。',
 '国家级', '河南省、河北省', '2006', 9800, 1),
(6, '吴桥杂技', '/upload/heritage/zaaji.jpg', NULL,
 '河北吴桥是中国杂技之乡，杂技技艺高超、种类丰富。',
 '吴桥杂技源远流长，以高难度的形体技巧和惊险的表演著称，包括马戏、魔术、柔术等多种门类，吴桥被誉为中国杂技之乡。',
 '国家级', '河北省', '2006', 1500, 1),
(7, '中国剪纸', '/upload/heritage/jianzhi.jpg', NULL,
 '以剪刀或刻刀在纸上镂空的艺术，民间美术的典型代表。',
 '剪纸是中国最普及的民间传统艺术之一，以剪刀或刻刀在纸上创作，题材丰富、风格多样，广泛用于节庆装饰与民俗活动，2009年列入人类非物质文化遗产代表作名录。',
 '国家级', '全国', '2006', 7300, 1),
(7, '苏绣', '/upload/heritage/suxiu.jpg', NULL,
 '中国四大名绣之一，以精细雅洁、色彩清丽著称。',
 '苏绣发源于苏州，以针法细腻、色彩和谐、绣面平整洁净著称，与湘绣、粤绣、蜀绣并称中国四大名绣，是江南刺绣艺术的杰出代表。',
 '国家级', '江苏省', '2006', 2600, 1),
(8, '景德镇手工制瓷技艺', '/upload/heritage/jingdezhen.jpg', NULL,
 '江西景德镇千年窑火不断，制瓷技艺精湛，享誉世界。',
 '景德镇制瓷历史悠久，以高岭土为原料，经制坯、施釉、烧制等数十道工序，产品以白如玉、明如镜、薄如纸、声如磬著称，是中国手工制瓷技艺的杰出代表。',
 '国家级', '江西省', '2006', 4200, 1),
(8, '宜兴紫砂陶制作技艺', '/upload/heritage/zisha.jpg', NULL,
 '江苏宜兴紫砂壶制作技艺，集实用与艺术于一体。',
 '宜兴紫砂陶以独特的紫砂泥料和手工拍打成型技艺著称，尤以紫砂壶闻名，器形古朴、泡茶留香，集实用性、艺术性与文化内涵于一体。',
 '国家级', '江苏省', '2006', 3100, 1),
(9, '中医针灸', '/upload/heritage/zhenjiu.jpg', NULL,
 '以针刺与艾灸治疗疾病的中医传统疗法，影响遍及世界。',
 '针灸是以针刺穴位和艾灸为主要手段的中医传统疗法，具有完整的经络腧穴理论体系，2010年列入人类非物质文化遗产代表作名录，在世界范围广泛应用。',
 '国家级', '全国', '2010', 11000, 1),
(9, '藏医药', '/upload/heritage/zangyao.jpg', NULL,
 '藏族传统医学体系，融合高原独特医药经验。',
 '藏医药是藏族人民在高原环境中长期实践形成的传统医学体系，代表著作《四部医典》影响深远，对高原常见病具有独特疗效。',
 '国家级', '西藏自治区', '2006', 1600, 1),
(10, '春节', '/upload/heritage/chunjie.jpg', NULL,
 '中华民族最隆重、最盛大的传统节日，蕴含着丰富的民俗文化。',
 '春节是中国最重要、最盛大的传统节日，期间举行贴春联、放鞭炮、吃年夜饭、拜年、舞龙舞狮等丰富民俗活动，承载着团圆、祈福等深厚文化内涵，是中华文化的重要标识。',
 '国家级', '全国', '2006', 20000, 1),
(10, '端午节', '/upload/heritage/duanwu.jpg', NULL,
 '以纪念屈原为核心的中华传统节日，有赛龙舟、吃粽子等习俗。',
 '端午节为农历五月初五，起源与纪念屈原相关，有赛龙舟、吃粽子、挂艾草、佩香囊等丰富习俗，2009年列入人类非物质文化遗产代表作名录。',
 '国家级', '全国', '2006', 6800, 1);

-- 轮播图（关联非遗项目）
INSERT INTO banner (heritage_id, title, image, sort, status) VALUES
(8, '京剧——国粹之美', '/upload/heritage/jingju.jpg', 1, 1),
(17, '中医针灸——千年智慧', '/upload/heritage/zhenjiu.jpg', 2, 1),
(7, '昆曲——百戏之祖', '/upload/heritage/kunqu.jpg', 3, 1);

-- 宣传视频
INSERT INTO video (title, cover, url, description, status) VALUES
('昆曲《牡丹亭》选段', '/upload/heritage/kunqu.jpg', '/upload/video/kunqu.mp4', '经典昆曲剧目《牡丹亭》精彩选段欣赏', 1),
('中国剪纸技艺展示', '/upload/heritage/jianzhi.jpg', '/upload/video/jianzhi.mp4', '非遗传承人现场演示传统剪纸技艺', 1),
('太极拳教学演示', '/upload/heritage/taiji.jpg', '/upload/video/taiji.mp4', '二十四式太极拳动作分解教学', 1);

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
