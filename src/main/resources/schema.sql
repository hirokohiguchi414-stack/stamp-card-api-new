CREATE TABLE IF NOT EXISTS participants (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS stamps (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  participant_id BIGINT NOT NULL,
  stamp_no INT NOT NULL,
  stamped_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_stamps_participant
    FOREIGN KEY (participant_id) REFERENCES participants(id)
    ON DELETE CASCADE,
  CONSTRAINT uq_participant_stamp
    UNIQUE (participant_id, stamp_no)
);
