-- 기존 tbl_memo를 사용하는 경우에만 실행하세요.
-- CHANGE_TO_YOUR_LOGIN_ID를 기존 메모의 소유자 admin_id로 바꾼 뒤 전체 스크립트를 실행하세요.
USE db_member;

ALTER TABLE tbl_memo
  ADD COLUMN admin_id VARCHAR(100) NULL AFTER memoNo;

UPDATE tbl_memo
SET admin_id = 'CHANGE_TO_YOUR_LOGIN_ID'
WHERE admin_id IS NULL;

ALTER TABLE tbl_memo
  MODIFY admin_id VARCHAR(100) NOT NULL,
  MODIFY memoTitle VARCHAR(200) NOT NULL,
  MODIFY memoContent TEXT NOT NULL,
  MODIFY memoRegDate TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  MODIFY memoModDate TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  ADD KEY idx_tbl_memo_admin_id_memo_no (admin_id, memoNo);
