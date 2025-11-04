-- 鲸灵私域商城系统初始数据
USE jingling_mall;

-- 插入测试商品分类
INSERT INTO `product_category` (`name`, `parent_id`, `level`, `sort`, `status`) VALUES
('电子产品', 0, 1, 1, 1),
('服装鞋帽', 0, 1, 2, 1),
('食品饮料', 0, 1, 3, 1),
('图书音像', 0, 1, 4, 1),
('家居用品', 0, 1, 5, 1);

-- 插入测试商品
INSERT INTO `product` (`category_id`, `name`, `description`, `price`, `original_price`, `stock`, `status`, `is_hot`, `is_new`) VALUES
(1, 'iPhone 15 Pro', '苹果最新旗舰手机，A17 Pro芯片，钛金属设计', 7999.00, 8999.00, 100, 1, 1, 1),
(1, '华为 Mate 60 Pro', '华为旗舰手机，麒麟9000S芯片，卫星通信', 6999.00, 7999.00, 80, 1, 1, 1),
(1, '小米13 Ultra', '小米影像旗舰，徕卡光学镜头', 5999.00, 6499.00, 120, 1, 1, 0),
(2, '耐克运动鞋', '经典款运动休闲鞋', 499.00, 699.00, 200, 1, 0, 0),
(2, '阿迪达斯T恤', '夏季新款运动T恤', 299.00, 399.00, 150, 1, 0, 1),
(3, '茅台飞天', '贵州茅台酒 53度 500ml', 2999.00, 3299.00, 50, 1, 1, 0),
(3, '农夫山泉矿泉水', '天然矿泉水 550ml*24瓶', 39.90, 49.90, 500, 1, 0, 0),
(4, '三体全集', '刘慈欣科幻小说套装', 99.00, 129.00, 300, 1, 1, 0),
(5, '小米扫地机器人', '智能规划清扫', 1999.00, 2499.00, 60, 1, 1, 1);

-- 插入测试会员（密码为123456的BCrypt加密，实际应用需要加密）
INSERT INTO `member` (`username`, `password`, `nickname`, `phone`, `email`, `level`, `points`, `balance`, `status`) VALUES
('testuser', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '测试用户', '13800138000', 'test@example.com', 1, 100, 1000.00, 1),
('vipuser', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', 'VIP用户', '13900139000', 'vip@example.com', 3, 5000, 10000.00, 1),
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '管理员', '13700137000', 'admin@example.com', 4, 10000, 100000.00, 1);

-- 插入测试促销活动
INSERT INTO `promotion` (`name`, `description`, `type`, `discount_type`, `discount_value`, `min_amount`, `start_time`, `end_time`, `status`) VALUES
('双十一大促', '全场满减活动', 1, 1, 100.00, 1000.00, '2024-11-01 00:00:00', '2024-11-12 23:59:59', 1),
('新品8折', '新品限时折扣', 2, 2, 8.00, 0.00, '2024-01-01 00:00:00', '2024-12-31 23:59:59', 1);

-- 插入测试优惠券
INSERT INTO `coupon` (`name`, `type`, `discount_type`, `discount_value`, `min_amount`, `total_count`, `limit_receive`, `start_time`, `end_time`, `valid_days`, `status`) VALUES
('新人专享券', 3, 1, 50.00, 200.00, 1000, 1, '2024-01-01 00:00:00', '2024-12-31 23:59:59', 30, 1),
('满减券100-20', 1, 1, 20.00, 100.00, 5000, 3, '2024-01-01 00:00:00', '2024-12-31 23:59:59', 30, 1);
