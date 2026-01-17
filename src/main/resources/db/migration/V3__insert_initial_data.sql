-- 初期データ挿入
-- テストユーザー作成
INSERT INTO users (name, email, avatar, created_at) VALUES
('田中太郎', 'tanaka@example.com', 'https://example.com/avatar1.jpg', NOW()),
('佐藤花子', 'sato@example.com', 'https://example.com/avatar2.jpg', NOW()),
('鈴木次郎', 'suzuki@example.com', 'https://example.com/avatar3.jpg', NOW()),
('高橋美咲', 'takahashi@example.com', 'https://example.com/avatar4.jpg', NOW()),
('山田健太', 'yamada@example.com', 'https://example.com/avatar5.jpg', NOW());

-- デートプランデータ作成
INSERT INTO date_plans (title, description, plan_date, location, time, category, image_url, created_at, updated_at, user_id, likes, comments) VALUES
('渋谷カフェ巡り', '渋谷の人気カフェをいくつか回るデートプラン。スイーツとコーヒーを楽しみながら素敵な時間を過ごせます。', '2024-12-25 14:00:00', '渋谷駅周辺', '14:00-17:00', 'カフェ', 'https://example.com/cafe.jpg', NOW(), NOW(), 1, 15, 8),
('映画とディナー', '新宿で最新映画を観て、その後にディナーを楽しむプラン。ロマンチックな夜を過ごせます。', '2024-12-26 18:00:00', '新宿TOHOシネマズ', '18:00-22:00', '映画', 'https://example.com/movie.jpg', NOW(), NOW(), 2, 23, 12),
('代々木公園散策', '代々木公園でピクニックしながら自然を楽しむデート。桜の季節にもおすすめです。', '2024-12-27 11:00:00', '代々木公園', '11:00-15:00', 'アウトドア', 'https://example.com/park.jpg', NOW(), NOW(), 1, 8, 5),
('銀座ショッピング', '銀座のブランドショップを回りながらショッピングを楽しむデートプラン。', '2024-12-28 13:00:00', '銀座中央通り', '13:00-18:00', 'ショッピング', 'https://example.com/shopping.jpg', NOW(), NOW(), 3, 12, 6),
('東京タワー夜景', '東京タワーからの夜景を楽しみながらディナーをするロマンチックなプラン。', '2024-12-29 19:00:00', '東京タワー', '19:00-22:00', '観光', 'https://example.com/tower.jpg', NOW(), NOW(), 2, 31, 15),
('秋葉原アニメ散策', 'アニメショップやメイドカフェを巡るポップカルチャーデート。', '2024-12-30 15:00:00', '秋葉原駅周辺', '15:00-20:00', 'アニメ', 'https://example.com/anime.jpg', NOW(), NOW(), 4, 18, 9),
('ディズニーランド', '夢のような一日を過ごせるディズニーランドデート。特別な日にぴったりです。', '2024-12-31 09:00:00', '東京ディズニーランド', '09:00-21:00', 'テーマパーク', 'https://example.com/disney.jpg', NOW(), NOW(), 3, 45, 22),
('博物館とカフェ', '上野公園で博物館を見学した後にカフェで一息ついて過ごす文化的なデート。', '2025-01-01 10:00:00', '上野公園', '10:00-16:00', '文化', 'https://example.com/museum.jpg', NOW(), NOW(), 5, 9, 4),
('水族館デート', 'すみだ水族館で美しい水槽と海洋生物を眺めながらロマンチックな時間を過ごす。', '2025-01-02 12:00:00', 'すみだ水族館', '12:00-17:00', '水族館', 'https://example.com/aquarium.jpg', NOW(), NOW(), 4, 27, 13),
('温泉旅行', '日帰りで温泉に行ってリラックスするデートプラン。心身ともに癒されます。', '2025-01-03 10:00:00', '箱根温泉', '10:00-18:00', '温泉', 'https://example.com/onsen.jpg', NOW(), NOW(), 5, 19, 8);
