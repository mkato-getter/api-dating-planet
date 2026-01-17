# Planet - Dating Plan Application

デートプランの共有・管理アプリケーション

## 前提条件

- Java 17
- Gradle
- MySQL 8.0+
- RDSインスタンス（設定済み）

## 初期化手順

### 1. データベース接続設定

RDS接続情報が`application.yml`のprodプロファイルに設定されていることを確認してください。

### 2. データベースマイグレーション

以下のSQLファイルを順番に実行してテーブルを作成してください：

```bash
# MySQLクライアントでRDSに接続
mysql -h planet-instance.c5ia62igallc.ap-northeast-1.rds.amazonaws.com \
      -P 3307 \
      -u admin \
      -p planet

# マイグレーションファイルを実行
source src/main/resources/db/migration/V1__create_users_table.sql
source src/main/resources/db/migration/V2__create_date_plans_table.sql
```

または、個別のSQLファイルとして実行：

```bash
# V1__create_users_table.sql
mysql -h planet-instance.c5ia62igallc.ap-northeast-1.rds.amazonaws.com \
      -P 3307 \
      -u admin \
      -p planet < src/main/resources/db/migration/V1__create_users_table.sql

# V2__create_date_plans_table.sql
mysql -h planet-instance.c5ia62igallc.ap-northeast-1.rds.amazonaws.com \
      -P 3307 \
      -u admin \
      -p planet < src/main/resources/db/migration/V2__create_date_plans_table.sql

# V3__insert_initial_data.sql（初期データ挿入）
mysql -h planet-instance.c5ia62igallc.ap-northeast-1.rds.amazonaws.com \
      -P 3307 \
      -u admin \
      -p planet < src/main/resources/db/migration/V3__insert_initial_data.sql
```

#### 簡易マイグレーションコマンド

プロジェクトルートに以下のシェルスクリプトを作成してください：

**migrate.sh**
```bash
#!/bin/bash

# RDS接続情報
HOST="planet-instance.c5ia62igallc.ap-northeast-1.rds.amazonaws.com"
PORT="3307"
USER="admin"
PASS="9o9awyD7o2OnPt0njUr7"
DB="planet"

# 全テーブル生成
migrate_create() {
    echo "Creating tables..."
    mysql -h $HOST -P $PORT -u $USER -p$PASS $DB < src/main/resources/db/migration/V1__create_users_table.sql
    mysql -h $HOST -P $PORT -u $USER -p$PASS $DB < src/main/resources/db/migration/V2__create_date_plans_table.sql
    echo "Tables created!"
}

# 全テーブル削除
migrate_drop() {
    echo "Dropping tables..."
    mysql -h $HOST -P $PORT -u $USER -p$PASS $DB -e "DROP TABLE IF EXISTS date_plans, users;"
    echo "Tables dropped!"
}

# 初期データ挿入
migrate_seed() {
    echo "Inserting initial data..."
    mysql -h $HOST -P $PORT -u $USER -p$PASS $DB < src/main/resources/db/migration/V3__insert_initial_data.sql
    echo "Initial data inserted!"
}

# コマンドライン引数で実行
case "$1" in
    "create")
        migrate_create
        ;;
    "drop")
        migrate_drop
        ;;
    "seed")
        migrate_seed
        ;;
    "all")
        migrate_create
        migrate_seed
        ;;
    *)
        echo "Usage: $0 {create|drop|seed|all}"
        echo "  create: Create all tables"
        echo "  drop:   Drop all tables"
        echo "  seed:   Insert initial data"
        echo "  all:    Create tables and insert initial data"
        ;;
esac
```

実行コマンド：
```bash
chmod +x migrate.sh

# 全テーブル生成
./migrate.sh create

# 全テーブル削除
./migrate.sh drop

# 初期データ挿入
./migrate.sh seed

# 全工程一括実行（テーブル生成 + 初期データ挿入）
./migrate.sh all
```

### 3. アプリケーション起動

開発環境（モックモード）：
```bash
./gradlew bootRun
```

本番環境（RDS接続）：
```bash
./gradlew bootRun --args='--spring.profiles.active=prod'
```

## APIエンドポイント

- `GET /api/date-plans` - デートプラン一覧取得
- `POST /api/date-plans` - デートプラン作成
- `GET /api/users` - ユーザー一覧取得

## 技術スタック

- Spring Boot 3.5.6
- MyBatis
- MySQL 8.0
- Gradle
