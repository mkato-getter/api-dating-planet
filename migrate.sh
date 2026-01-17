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
