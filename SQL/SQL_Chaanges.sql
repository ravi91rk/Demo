-- Create a sequence for Jewelry IDs
CREATE SEQUENCE JEWELRY_SEQ
START WITH 1       -- Starting value
INCREMENT BY 1     -- Increment for each new ID
NOCACHE            -- Do not cache sequence values (optional)
NOCYCLE;           -- Do not cycle back to start when max value is reached

CREATE SEQUENCE USER_SEQ
START WITH 1       -- Starting value
INCREMENT BY 1     -- Increment for each new ID
NOCACHE            -- Do not cache sequence values (optional)
NOCYCLE;           -- Do not cycle back to start when max value is reached


CREATE SEQUENCE cloth_seq
START WITH 1       -- Starting value
INCREMENT BY 1     -- Increment for each new ID
NOCACHE            -- Do not cache sequence values (optional)
NOCYCLE;           -- Do not cycle back to start when max value is reached
