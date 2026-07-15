ALTER TABLE organizations
    ADD COLUMN cnpj VARCHAR(14),
    ADD COLUMN email VARCHAR(255),
    ADD COLUMN phone VARCHAR(20),
    ADD COLUMN address_street VARCHAR(255),
    ADD COLUMN address_number VARCHAR(20),
    ADD COLUMN address_complement VARCHAR(255),
    ADD COLUMN address_neighborhood VARCHAR(255),
    ADD COLUMN address_city VARCHAR(255),
    ADD COLUMN address_state CHAR(2),
    ADD COLUMN address_zip_code VARCHAR(8),
    ADD COLUMN logo_url VARCHAR(500),
    ADD COLUMN brand_color VARCHAR(7);

UPDATE organizations
SET cnpj                 = '00000000000191',
    email                = 'dev@inventra.local',
    address_street       = 'Unknown',
    address_number       = 'S/N',
    address_neighborhood = 'Unknown',
    address_city         = 'Unknown',
    address_state        = 'SP',
    address_zip_code     = '00000000'
WHERE cnpj IS NULL;

ALTER TABLE organizations
    ALTER COLUMN cnpj SET NOT NULL,
    ALTER COLUMN email SET NOT NULL,
    ALTER COLUMN address_street SET NOT NULL,
    ALTER COLUMN address_number SET NOT NULL,
    ALTER COLUMN address_neighborhood SET NOT NULL,
    ALTER COLUMN address_city SET NOT NULL,
    ALTER COLUMN address_state SET NOT NULL,
    ALTER COLUMN address_zip_code SET NOT NULL;

ALTER TABLE organizations
    DROP CONSTRAINT uk_organizations_name,
    ADD CONSTRAINT uk_organizations_cnpj UNIQUE (cnpj);
