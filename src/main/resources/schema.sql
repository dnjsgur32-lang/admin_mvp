CREATE TABLE IF NOT EXISTS branch
(
    branch_id  BIGINT PRIMARY KEY AUTO_INCREMENT,
    branch_nm  VARCHAR(100) NOT NULL,
    use_yn     CHAR(1)      NOT NULL DEFAULT 'Y',
    del_yn     CHAR(1)      NOT NULL DEFAULT 'N',
    created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(50)  NULL,
    updated_at DATETIME     NULL,
    updated_by VARCHAR(50)  NULL
);

CREATE TABLE IF NOT EXISTS sport
(
    sport_id   BIGINT PRIMARY KEY AUTO_INCREMENT,
    sport_nm   VARCHAR(100) NOT NULL,
    use_yn     CHAR(1)      NOT NULL DEFAULT 'Y',
    del_yn     CHAR(1)      NOT NULL DEFAULT 'N',
    created_at DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(50)  NULL,
    updated_at DATETIME     NULL,
    updated_by VARCHAR(50)  NULL
);
