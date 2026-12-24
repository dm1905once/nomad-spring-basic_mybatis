CREATE DATABASE IF NOT EXISTS dev_db;
USE dev_db;

ALTER TABLE user_details DROP FOREIGN KEY fk_user_details;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS user_details;
DROP TABLE IF EXISTS users_addresses;
DROP TABLE IF EXISTS addresses;

set default_storage_engine = InnoDB ;

CREATE TABLE users
(
    username    VARCHAR(16),
    first_name  VARCHAR(20),
    last_name   VARCHAR(20),
    PRIMARY KEY (username)
);

# 1-1
CREATE TABLE user_details
(
    username    VARCHAR(16),
    phone       VARCHAR(16),
    email       VARCHAR(40) NOT NULL,
    PRIMARY KEY (username),
    CONSTRAINT fk_user_details
        FOREIGN KEY (username) REFERENCES users (username) ON DELETE CASCADE
);

# 1-Many
# CREATE TABLE addresses
# (
#     id      INT AUTO_INCREMENT,
#     street1 VARCHAR(40) NOT NULL,
#     street2 VARCHAR(40),
#     city    VARCHAR(20) NOT NULL,
#     PRIMARY KEY (id)
# );
#
# CREATE TABLE users_addresses
# (
#     username     VARCHAR(16) NOT NULL,
#     address_id   INT         NOT NULL,
#     address_type ENUM ('HOME','WORK'),
#     FOREIGN KEY (username) REFERENCES users (username) ON DELETE CASCADE,
#     FOREIGN KEY (address_id) REFERENCES addresses (id) ON DELETE CASCADE,
#     PRIMARY KEY (username, address_id)
# );
