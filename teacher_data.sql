-- 为用户ID为2的教师生成测试数据
-- 包含3个课程和8个商品

-- 插入课程数据（至少3个）
INSERT INTO course (title, description, cover_url, price, teacher_id, category_id, audit_status, status, created_at, updated_at) VALUES
('国画基础入门', '适合零基础学员学习国画基础，从握笔姿势到基本笔法，循序渐进掌握国画精髓', 'http://192.168.116.1:9000/bishe/course1.jpg', 99.00, 2, 1, 1, 1, NOW(), NOW()),
('硬笔书法进阶', '提升硬笔书法技巧，学习楷书、行书、草书等多种字体，适合有一定基础的学员', 'http://192.168.116.1:9000/bishe/course2.jpg', 129.00, 2, 2, 1, 1, NOW(), NOW()),
('水墨山水技法', '深入学习水墨山水画技法，包括山石、树木、云水等元素的画法，创作完整山水作品', 'http://192.168.116.1:9000/bishe/course3.jpg', 199.00, 2, 3, 1, 1, NOW(), NOW());

-- 插入课程章节数据（每个课程至少2个章节）
INSERT INTO course_section (course_id, title, video_url, duration, sort_order, created_at) VALUES
(1, '第一章：国画工具介绍', 'http://192.168.116.1:9000/bishe/video1.mp4', 600, 1, NOW()),
(1, '第二章：基本笔法练习', 'http://192.168.116.1:9000/bishe/video2.mp4', 900, 2, NOW()),
(2, '第一章：硬笔书法基础', 'http://192.168.116.1:9000/bishe/video3.mp4', 720, 1, NOW()),
(2, '第二章：楷书练习', 'http://192.168.116.1:9000/bishe/video4.mp4', 1080, 2, NOW()),
(3, '第一章：山水画基础', 'http://192.168.116.1:9000/bishe/video5.mp4', 840, 1, NOW()),
(3, '第二章：山石画法', 'http://192.168.116.1:9000/bishe/video6.mp4', 1200, 2, NOW());

-- 插入课程资料数据（每个课程至少2个资料）
INSERT INTO course_material (course_id, name, file_url, type, created_at) VALUES
(1, '国画工具清单.pdf', 'http://192.168.116.1:9000/bishe/material1.pdf', 'pdf', NOW()),
(1, '基本笔法图解.pdf', 'http://192.168.116.1:9000/bishe/material2.pdf', 'pdf', NOW()),
(2, '硬笔书法字帖.pdf', 'http://192.168.116.1:9000/bishe/material3.pdf', 'pdf', NOW()),
(2, '楷书范字.pdf', 'http://192.168.116.1:9000/bishe/material4.pdf', 'pdf', NOW()),
(3, '山水画素材包.zip', 'http://192.168.116.1:9000/bishe/material5.zip', 'zip', NOW()),
(3, '山水画技法手册.pdf', 'http://192.168.116.1:9000/bishe/material6.pdf', 'pdf', NOW());

-- 插入商品数据（至少8个）
INSERT INTO product (name, description, price, stock, image_url, teacher_id, category_id, status, created_at, updated_at) VALUES
('毛笔套装', '专业国画毛笔套装，包含大中小号毛笔各一支，适合初学者使用', 68.00, 100, 'http://192.168.116.1:9000/bishe/product1.jpg', 2, 1, 1, NOW(), NOW()),
('宣纸刀切', '优质宣纸，一刀切100张，适合练习和创作', 35.00, 200, 'http://192.168.116.1:9000/bishe/product2.jpg', 2, 1, 1, NOW(), NOW()),
('国画颜料12色', '专业国画颜料，12色套装，色彩鲜艳，易于调配', 45.00, 50, 'http://192.168.116.1:9000/bishe/product3.jpg', 2, 2, 1, NOW(), NOW()),
('砚台', '优质砚台，石质细腻，易于研磨，适合专业画家使用', 88.00, 30, 'http://192.168.116.1:9000/bishe/product4.jpg', 2, 1, 1, NOW(), NOW()),
('墨汁', '高级墨汁，黑度纯正，不易褪色，500ml装', 28.00, 150, 'http://192.168.116.1:9000/bishe/product5.jpg', 2, 1, 1, NOW(), NOW()),
('笔洗', '陶瓷笔洗，容量适中，易于清洗，附带笔架', 22.00, 80, 'http://192.168.116.1:9000/bishe/product6.jpg', 2, 1, 1, NOW(), NOW()),
('画毡', '优质画毡，吸水性好，尺寸适中，适合桌面绘画', 18.00, 120, 'http://192.168.116.1:9000/bishe/product7.jpg', 2, 1, 1, NOW(), NOW()),
('调色盘', '多格调色盘，陶瓷材质，易于清洗，适合调配多种颜色', 32.00, 60, 'http://192.168.116.1:9000/bishe/product8.jpg', 2, 2, 1, NOW(), NOW());
