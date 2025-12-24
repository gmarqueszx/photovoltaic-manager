CREATE TABLE photovoltaic_power_plant (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    owner VARCHAR(50) NOT NULL,
    street VARCHAR(30),
    number VARCHAR(5),
    neighborhood VARCHAR(30),
    city VARCHAR(30),
    state VARCHAR(30),
    country VARCHAR(30),
    zipcode VARCHAR(9),
    power_plant_components_id BIGINT
);

CREATE TABLE power_plant_components(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    inverter_brand VARCHAR(30) NOT NULL,
    inverter_model VARCHAR(30),
    inverter_power_w INTEGER NOT NULL ,
    module_brand VARCHAR(30) NOT NULL ,
    module_model VARCHAR(30),
    module_power_w INTEGER NOT NULL ,
    modules_installed INTEGER NOT NULL,
    kwp DECIMAL(10,2),
    photovoltaic_power_plant_id BIGINT
);

ALTER TABLE photovoltaic_power_plant
    ADD CONSTRAINT fk_components FOREIGN KEY (power_plant_components_id) REFERENCES
        power_plant_components(id);


ALTER TABLE power_plant_components
    ADD CONSTRAINT fk_components FOREIGN KEY (photovoltaic_power_plant_id) REFERENCES
     photovoltaic_power_plant(id);

ALTER TABLE photovoltaic_power_plant
    ADD CONSTRAINT uc_components UNIQUE (power_plant_components_id);


ALTER TABLE power_plant_components
    ADD CONSTRAINT uc_components2 UNIQUE (photovoltaic_power_plant_id);