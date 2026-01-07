-- 1. 用人单位表
CREATE TABLE unit (
    unit_id INT PRIMARY KEY AUTO_INCREMENT,
    unit_name VARCHAR(100) NOT NULL,
    unit_address VARCHAR(200)
);

-- 2. 管理员表
CREATE TABLE admin (
    admin_id INT PRIMARY KEY AUTO_INCREMENT,
    admin_name VARCHAR(50) NOT NULL,
    admin_password VARCHAR(100) NOT NULL
);

-- 3. 单位工作人员表
CREATE TABLE unit_staff (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    user_name VARCHAR(50) NOT NULL,
    user_password VARCHAR(100) NOT NULL,
    gender CHAR(2) NULL CHECK (gender IN ('男', '女')),
    age INT CHECK (age BETWEEN 18 AND 65),
    unit_id INT,
    FOREIGN KEY (unit_id) REFERENCES unit(unit_id) ON DELETE CASCADE
);

-- 4. 求职用户表
CREATE TABLE job_seeker (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    user_name VARCHAR(50) NOT NULL,
    user_password VARCHAR(100) NOT NULL,
    gender CHAR(2) NOT NULL CHECK (gender IN ('男', '女')),
    age INT CHECK (age BETWEEN 18 AND 65),
    address VARCHAR(200),
    job_status VARCHAR(20) DEFAULT '待就业'
);

-- 5. 岗位表（避免保留字）
CREATE TABLE job_position (
    position_id INT PRIMARY KEY AUTO_INCREMENT,
    position_type VARCHAR(50) NOT NULL,
    position_name VARCHAR(100),
    required_num INT NOT NULL CHECK (required_num > 0),
    hired_num INT DEFAULT 0 CHECK (hired_num >= 0),
    position_requirement TEXT,
    unit_id INT,
    status VARCHAR(20) DEFAULT '招聘中',
    FOREIGN KEY (unit_id) REFERENCES unit(unit_id) ON DELETE CASCADE,
    CHECK (hired_num <= required_num)
);

-- 6. 岗位发布记录表
CREATE TABLE publish (
    user_id INT,
    position_id INT,
    publish_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (user_id, position_id),
    FOREIGN KEY (user_id) REFERENCES unit_staff(user_id) ON DELETE CASCADE,
    FOREIGN KEY (position_id) REFERENCES job_position(position_id) ON DELETE CASCADE
);

-- 7. 聘用记录表（求职成功）
CREATE TABLE hire_record (
    hire_id INT PRIMARY KEY AUTO_INCREMENT,
    job_seeker_id INT NOT NULL,
    position_id INT NOT NULL,
    hire_date DATE DEFAULT (CURDATE()),
    FOREIGN KEY (job_seeker_id) REFERENCES job_seeker(user_id) ON DELETE CASCADE,
    FOREIGN KEY (position_id) REFERENCES job_position(position_id) ON DELETE CASCADE
);

-- 8. 账单表
CREATE TABLE bill (
    bill_id INT PRIMARY KEY AUTO_INCREMENT,
    bill_type VARCHAR(50) NOT NULL,
    bill_object ENUM('求职者', '用人单位') NOT NULL,
    object_id INT NOT NULL,
    payment_status VARCHAR(10) DEFAULT '未缴费' CHECK(payment_status in('未缴费','已支付')),
    amount DECIMAL(10,2) NOT NULL CHECK (amount >= 0),
    payment_date DATE NULL,
    generate_date DATE DEFAULT (CURDATE())
);

CREATE TABLE resume (
    resume_id INT PRIMARY KEY AUTO_INCREMENT,
    job_seeker_id INT NOT NULL UNIQUE,
    real_name varchar(20),
    phone_number varchar(50),
    education_level VARCHAR(50),
    school_name VARCHAR(100),
    major VARCHAR(100),
    graduation_year YEAR,
    work_experience TEXT,
    skills TEXT,
    self_evaluation TEXT,
    FOREIGN KEY (job_seeker_id) REFERENCES job_seeker(user_id) ON DELETE CASCADE
);

-- 触发器：当有新的聘用记录时，更新岗位的已聘用人数
DELIMITER //

CREATE TRIGGER update_hired_num_after_hire 
AFTER INSERT ON hire_record
FOR EACH ROW
BEGIN
    UPDATE job_position
    SET hired_num = hired_num + 1,
        status = CASE 
            WHEN hired_num + 1 >= required_num THEN '已招满'
            ELSE '招聘中'
        END
    WHERE position_id = NEW.position_id;
END //

-- 触发器：当聘用记录被删除时，减少岗位的已聘用人数
CREATE TRIGGER update_hired_num_after_hire_delete 
AFTER DELETE ON hire_record
FOR EACH ROW
BEGIN
    UPDATE job_position
    SET hired_num = hired_num - 1,
        status = '招聘中'
    WHERE position_id = OLD.position_id AND hired_num > 0;
END //

-- 触发器：当岗位发布记录被插入时，自动记录发布时间
CREATE TRIGGER set_publish_time 
BEFORE INSERT ON publish
FOR EACH ROW
BEGIN
    IF NEW.publish_time IS NULL THEN
        SET NEW.publish_time = NOW();
    END IF;
END //

-- 触发器：当账单支付状态更新为已支付时，自动记录支付日期
CREATE TRIGGER set_payment_date 
BEFORE UPDATE ON bill
FOR EACH ROW
BEGIN
    IF NEW.payment_status = '已支付' AND OLD.payment_status != '已支付' THEN
    SET NEW.payment_date = CURDATE();
    END IF;
END //

-- 存储过程：添加新岗位
CREATE PROCEDURE AddJobPosition(
    IN p_position_type VARCHAR(50),
    IN p_position_name VARCHAR(100),
    IN p_required_num INT,
    IN p_position_requirement TEXT,
    IN p_unit_id INT
)
BEGIN
    INSERT INTO job_position (position_type, position_name, required_num, position_requirement, unit_id, status)
    VALUES (p_position_type, p_position_name, p_required_num, p_position_requirement, p_unit_id, '招聘中');
END //

-- 存储过程：为求职者创建简历
CREATE PROCEDURE CreateResume(
    IN p_job_seeker_id INT,
    IN p_real_name VARCHAR(20),
    IN p_phone_number VARCHAR(50),
    IN p_education_level VARCHAR(50),
    IN p_school_name VARCHAR(100),
    IN p_major VARCHAR(100),
    IN p_graduation_year YEAR,
    IN p_work_experience TEXT,
    IN p_skills TEXT,
    IN p_self_evaluation TEXT
)
BEGIN
    INSERT INTO Resume (job_seeker_id, real_name, phone_number, education_level, school_name, major, graduation_year, work_experience, skills, self_evaluation)
    VALUES (p_job_seeker_id, p_real_name, p_phone_number, p_education_level, p_school_name, p_major, p_graduation_year, p_work_experience, p_skills, p_self_evaluation);
END //

-- 存储过程：创建聘用记录
CREATE PROCEDURE CreateHireRecord(
    IN p_job_seeker_id INT,
    IN p_position_id INT
)
BEGIN
    INSERT INTO hire_record (job_seeker_id, position_id)
    VALUES (p_job_seeker_id, p_position_id);
END //

-- 存储过程：生成账单
CREATE PROCEDURE GenerateBill(
    IN p_bill_type VARCHAR(50),
    IN p_bill_object ENUM('求职者', '用人单位'),
    IN p_object_id INT,
    IN p_amount DECIMAL(10,2)
)
BEGIN
    INSERT INTO bill (bill_type, bill_object, object_id, amount)
    VALUES (p_bill_type, p_bill_object, p_object_id, p_amount);
END //

-- 存储过程：获取单位的岗位统计信息
CREATE PROCEDURE GetUnitStatistics(
    IN p_unit_id INT
)
BEGIN
    SELECT 
        e.unit_name,
        COUNT(DISTINCT jp.position_id) AS total_positions,
        SUM(jp.required_num) AS total_required,
        SUM(jp.hired_num) AS total_hired,
        COUNT(hr.hire_id) AS total_hired_seekers
    FROM unit e
    LEFT JOIN job_position jp ON e.unit_id = jp.unit_id
    LEFT JOIN hire_record hr ON jp.position_id = hr.position_id
    WHERE e.unit_id = p_unit_id
    GROUP BY e.unit_id, e.unit_name;
END //

-- 存储过程：获取求职者状态统计
CREATE PROCEDURE GetJobSeekerStatus()
BEGIN
    SELECT 
        job_status,
        COUNT(*) AS count
    FROM job_seeker
    GROUP BY job_status;
END //

DELIMITER ;

-- 插入管理员数据
INSERT INTO Admin (admin_name, admin_password) VALUES
('admin1', 'password123'),
('admin2', 'admin456'),
('system_admin', 'syspass789'),
('main_admin', 'mainpass'),
('super_admin', 'superpass123');

-- 插入用人单位数据
INSERT INTO unit (unit_name, unit_address) VALUES
('华为技术有限公司', '广东省深圳市龙岗区华为基地'),
('腾讯科技有限公司', '广东省深圳市南山区科技园'),
('阿里巴巴集团', '浙江省杭州市西湖区文一西路'),
('百度在线网络技术有限公司', '北京市海淀区上地十街'),
('字节跳动有限公司', '北京市海淀区知春路');

-- 插入单位工作人员数据
INSERT INTO unit_staff (user_name, user_password, gender, age, unit_id) VALUES
('staff_zhang', 'password123', '男', 30, 1),
('staff_lin', 'password456', '女', 28, 1),
('staff_wang', 'password789', '男', 35, 2),
('staff_chen', 'password321', '女', 26, 2),
('staff_yang', 'password654', '男', 32, 3),
('staff_zhou', 'password987', '女', 29, 3),
('staff_wu', 'password147', '男', 31, 4),
('staff_cheng', 'password258', '女', 27, 4),
('staff_liu', 'password369', '男', 33, 5),
('staff_he', 'password741', '女', 25, 5);

-- 插入求职用户数据
INSERT INTO job_seeker (user_name, user_password, gender, age, address, job_status) VALUES
('liu', 'seeker123', '男', 26, '北京市朝阳区', '待就业'),
('chen', 'seeker456', '女', 24, '上海市浦东新区', '求职中'),
('yang', 'seeker789', '男', 30, '广州市天河区', '已就业'),
('huang', 'seeker321', '女', 28, '深圳市南山区', '待就业'),
('zhou', 'seeker654', '男', 32, '杭州市西湖区', '求职中'),
('wu', 'seeker987', '女', 25, '南京市鼓楼区', '待就业'),
('cheng', 'seeker147', '男', 29, '成都市高新区', '已就业'),
('lin', 'seeker258', '女', 27, '武汉市洪山区', '求职中'),
('he', 'seeker369', '男', 31, '西安市雁塔区', '待就业'),
('gao', 'seeker741', '女', 23, '重庆市渝中区', '求职中');

-- 插入岗位数据
INSERT INTO job_position (position_type, position_name, required_num, position_requirement, unit_id, status) VALUES
('软件工程师', '高级Java开发工程师', 5, '本科以上学历，3年以上Java开发经验，熟悉Spring框架', 1, '招聘中'),
('产品经理', '高级产品经理', 2, '5年以上产品经验，有互联网产品经验者优先', 1, '招聘中'),
('UI设计师', '资深UI设计师', 3, '2年以上UI设计经验，熟练使用Sketch、Figma等工具', 1, '已招满'),
('测试工程师', '自动化测试工程师', 4, '2年以上软件测试经验，熟悉自动化测试', 2, '招聘中'),
('运营专员', '用户运营专员', 6, '1年以上运营经验，有互联网行业经验者优先', 2, '招聘中'),
('数据分析师', '商业数据分析师', 2, '统计学或相关专业，熟练使用Python/R进行数据分析', 3, '招聘中'),
('算法工程师', '机器学习算法工程师', 3, '硕士以上学历，计算机相关专业，有机器学习经验', 3, '招聘中'),
('前端工程师', '资深前端开发工程师', 4, '3年以上前端开发经验，熟练掌握React/Vue框架', 4, '招聘中'),
('后端工程师', '高级后端开发工程师', 3, '3年以上后端开发经验，熟悉微服务架构', 4, '已招满'),
('市场专员', '品牌推广专员', 5, '市场营销相关专业，有品牌推广经验', 5, '招聘中');

-- 插入岗位发布记录数据
INSERT INTO publish (user_id, position_id) VALUES
(1, 1), (2, 2), (2, 3), (3, 4), (4, 5), (5, 6), (6, 7), (7, 8), (8, 9), (9, 10);

-- 插入聘用记录数据
INSERT INTO hire_record (job_seeker_id, position_id) VALUES
(1, 1), (2, 1), (3, 1), (4, 2), (5, 4), (6, 6), (7, 7), (8, 8), (9, 9), (10, 10);

-- 插入账单数据
INSERT INTO bill (bill_type, bill_object, object_id, amount, payment_status) VALUES
('岗位发布费', '用人单位', 1, 2000.00, '已支付'),
('服务费', '求职者', 1, 100.00, '未缴费'),
('岗位发布费', '用人单位', 2, 1500.00, '已支付'),
('高级服务费', '用人单位', 1, 5000.00, '未缴费'),
('简历查看费', '用人单位', 3, 300.00, '已支付'),
('会员服务费', '求职者', 2, 299.00, '未缴费'),
('岗位发布费', '用人单位', 4, 1800.00, '已支付'),
('增值服务费', '用人单位', 5, 1200.00, '未缴费'),
('求职服务费', '求职者', 3, 150.00, '已支付'),
('VIP服务费', '求职者', 4, 599.00, '未缴费');

-- 插入简历数据
INSERT INTO Resume (job_seeker_id, real_name, phone_number, education_level, school_name, major, graduation_year, work_experience, skills, self_evaluation) VALUES
(1, '张吉惟', '13800138001', '本科', '北京大学', '计算机科学与技术', 2020, '2年Java开发经验，熟悉Spring Boot、MyBatis框架', 'Java, Spring Boot, MySQL, Redis', '热爱编程，具有良好的团队协作能力'),
(2, '林国瑞', '13800138002', '硕士', '清华大学', '软件工程', 2021, '1年产品经理经验，负责过多个移动应用产品', '产品设计, 用户研究, 项目管理', '注重用户体验，逻辑思维能力强'),
(3, '林玟书', '13800138003', '本科', '复旦大学', '数字媒体技术', 2019, '3年UI/UX设计经验，参与过多个大型项目', 'Photoshop, Sketch, Figma, Axure', '设计感强，注重细节和用户体验'),
(4, '林雅南', '13800138004', '本科', '上海交通大学', '软件工程', 2020, '2年软件测试经验，熟悉自动化测试工具', 'Selenium, JUnit, TestNG, Postman', '认真负责，注重质量控制'),
(5, '江奕云', '13800138005', '硕士', '浙江大学', '工商管理', 2018, '5年互联网运营经验，擅长用户增长和活动策划', '数据分析, 活动策划, 用户运营', '具备敏锐的市场洞察力和执行能力'),
(6, '刘柏宏', '13800138006', '本科', '南京大学', '统计学', 2021, '1年数据分析经验，熟悉Python和SQL', 'Python, R, SQL, Excel', '数据敏感度高，善于从数据中发现问题'),
(7, '阮建安', '13800138007', '硕士', '华中科技大学', '计算机技术', 2019, '3年算法开发经验，专注于机器学习领域', 'Python, TensorFlow, PyTorch, 算法设计', '算法基础扎实，具备创新思维'),
(8, '林子帆', '13800138008', '本科', '西安交通大学', '计算机科学与技术', 2020, '2年前端开发经验，熟练掌握React和Vue', 'React, Vue, JavaScript, HTML/CSS', '技术热情高，学习能力强'),
(9, '夏志豪', '13800138009', '本科', '中山大学', '计算机科学与技术', 2019, '4年后端开发经验，熟悉微服务架构', 'Java, Spring Cloud, Docker, MySQL', '架构能力强，注重代码质量'),
(10, '李中冰', '13800138010', '本科', '四川大学', '市场营销', 2020, '2年市场推广经验，有品牌营销经验', '市场分析, 品牌推广, 活动策划', '沟通能力强，具备市场敏感度');
