-- Desktops
CALL sp_desktop_create('Dell', 'OptiPlex 3000', 'Office desktop', 'Intel i5-11400', 512, 8, 640000, 12, 400, 'Micro-ATX');
CALL sp_desktop_create('HP', 'EliteDesk 800 G6', 'Business desktop', 'Intel i7-10700', 1024, 16, 950000, 8, 500, 'Mini-Tower');
CALL sp_desktop_create('Lenovo', 'ThinkCentre M720', 'Reliable desktop', 'Intel i5-10500', 512, 8, 620000, 15, 450, 'Micro-ATX');
CALL sp_desktop_create('Acer', 'Veriton X', 'Compact office desktop', 'Intel i3-10100', 256, 8, 500000, 20, 350, 'Mini-Tower');
CALL sp_desktop_create('Asus', 'ExpertCenter D500', 'Mid-range desktop', 'Intel i5-11400', 512, 16, 700000, 10, 450, 'Micro-ATX');
CALL sp_desktop_create('Dell', 'OptiPlex 5080', 'High-performance desktop', 'Intel i7-10700', 1024, 16, 980000, 6, 550, 'Mini-Tower');
CALL sp_desktop_create('HP', 'ProDesk 600 G6', 'Office desktop', 'Intel i5-10500', 512, 8, 650000, 12, 400, 'Micro-ATX');
CALL sp_desktop_create('Lenovo', 'ThinkCentre M90', 'Powerful office desktop', 'Intel i7-10700', 1024, 16, 1200000, 5, 550, 'Mini-Tower');
CALL sp_desktop_create('Acer', 'Veriton N', 'Small form factor desktop', 'Intel i3-10100', 256, 8, 480000, 18, 350, 'Mini-Tower');
CALL sp_desktop_create('Asus', 'ExpertCenter D700', 'Performance desktop', 'Intel i7-11700', 2048, 32, 1450000, 4, 600, 'ATX');
CALL sp_desktop_create('Dell', 'OptiPlex 7070', 'Business desktop', 'Intel i5-10500', 512, 16, 720000, 10, 450, 'Micro-ATX');
CALL sp_desktop_create('HP', 'EliteDesk 900 G6', 'Premium desktop', 'Intel i9-10900', 2048, 32, 1750000, 3, 650, 'Mini-Tower');
CALL sp_desktop_create('Lenovo', 'ThinkCentre M80', 'Reliable desktop', 'Intel i5-10400', 512, 8, 600000, 15, 400, 'Micro-ATX');
CALL sp_desktop_create('Acer', 'Veriton M', 'Affordable desktop', 'Intel i3-10100', 256, 8, 450000, 20, 350, 'Mini-Tower');
CALL sp_desktop_create('Asus', 'ExpertCenter D800', 'High-end office desktop', 'Intel i7-11700', 1024, 16, 1250000, 6, 550, 'ATX');
CALL sp_desktop_create('Dell', 'OptiPlex 5090', 'Business desktop', 'Intel i7-10700', 1024, 16, 980000, 8, 500, 'Mini-Tower');
CALL sp_desktop_create('HP', 'ProDesk 400 G6', 'Entry-level desktop', 'Intel i3-10100', 256, 8, 500000, 18, 350, 'Micro-ATX');
CALL sp_desktop_create('Lenovo', 'ThinkCentre M70', 'Standard desktop', 'Intel i5-10400', 512, 8, 620000, 12, 400, 'Micro-ATX');
CALL sp_desktop_create('Acer', 'Veriton L', 'Small office desktop', 'Intel i3-10100', 256, 8, 480000, 20, 350, 'Mini-Tower');
CALL sp_desktop_create('Asus', 'ExpertCenter D900', 'High-performance desktop', 'Intel i9-10900', 2048, 32, 1750000, 3, 650, 'ATX');

-- Laptops
CALL sp_laptop_create('Apple', 'MacBook Pro 13"', 'Laptop for creatives', 'M2', 1024, 16, 1440000, 6, 13.3, TRUE, 3);
CALL sp_laptop_create('Dell', 'XPS 15', 'Powerful multimedia laptop', 'Intel i7-10750H', 1024, 16, 1250000, 8, 15.6, TRUE, 3);
CALL sp_laptop_create('HP', 'Spectre x360', 'Convertible laptop', 'Intel i7-1065G7', 512, 16, 1150000, 5, 13.3, TRUE, 2);
CALL sp_laptop_create('Lenovo', 'ThinkPad X1', 'Business ultrabook', 'Intel i7-1165G7', 1024, 16, 1300000, 7, 14.0, FALSE, 3);
CALL sp_laptop_create('Asus', 'ZenBook 14', 'Thin and light laptop', 'Intel i5-1135G7', 512, 8, 950000, 10, 14.0, FALSE, 2);
CALL sp_laptop_create('Acer', 'Swift 3', 'Budget ultrabook', 'Intel i5-1135G7', 512, 8, 850000, 12, 14.0, FALSE, 2);
CALL sp_laptop_create('Apple', 'MacBook Air', 'Lightweight laptop', 'M1', 512, 16, 1250000, 5, 13.3, TRUE, 2);
CALL sp_laptop_create('Dell', 'Inspiron 15', 'Standard laptop', 'Intel i5-1035G1', 512, 8, 800000, 15, 15.6, FALSE, 3);
CALL sp_laptop_create('HP', 'Pavilion 14', 'Affordable laptop', 'Intel i5-10210U', 256, 8, 720000, 20, 14.0, FALSE, 2);
CALL sp_laptop_create('Lenovo', 'IdeaPad 5', 'Value laptop', 'Intel i5-1135G7', 512, 8, 780000, 18, 15.6, FALSE, 3);
CALL sp_laptop_create('Asus', 'VivoBook 15', 'Everyday laptop', 'Intel i3-10110U', 256, 8, 650000, 22, 15.6, FALSE, 3);
CALL sp_laptop_create('Acer', 'Aspire 5', 'Affordable laptop', 'Intel i5-1035G1', 512, 8, 780000, 15, 15.6, FALSE, 2);
CALL sp_laptop_create('Apple', 'MacBook Pro 16"', 'Power laptop', 'M1 Pro', 2048, 32, 2500000, 3, 16.0, TRUE, 3);
CALL sp_laptop_create('Dell', 'Latitude 7410', 'Business laptop', 'Intel i7-10610U', 1024, 16, 1350000, 5, 14.0, FALSE, 3);
CALL sp_laptop_create('HP', 'EliteBook 840', 'Premium business laptop', 'Intel i7-10510U', 1024, 16, 1400000, 4, 14.0, FALSE, 3);
CALL sp_laptop_create('Lenovo', 'ThinkPad T14', 'Reliable business laptop', 'Intel i7-10510U', 1024, 16, 1300000, 5, 14.0, FALSE, 3);
CALL sp_laptop_create('Asus', 'ROG Zephyrus G14', 'Gaming laptop', 'AMD Ryzen 9 5900HS', 2048, 32, 2200000, 3, 14.0, TRUE, 2);
CALL sp_laptop_create('Acer', 'Predator Helios 300', 'Gaming laptop', 'Intel i7-10750H', 1024, 16, 1800000, 4, 15.6, TRUE, 3);

-- clients
CALL sp_client_create('11111111-1', 'Juan', 'Pérez', 'juan.perez@email.cl', '+56912345678', 'Santiago', 'Av. Libertador 123');
CALL sp_client_create('22222222-2', 'María', 'González', 'maria.gonzalez@email.cl', '+56987654321', 'Talca', 'Calle Larga 456');
CALL sp_client_create('33333333-3', 'Pedro', 'López', 'pedro.lopez@email.cl', '+56911223344', 'Concepción', 'Av. Los Pinos 789');
CALL sp_client_create('44444444-4', 'Ana', 'Rojas', 'ana.rojas@email.cl', '+56944332211', 'Valparaíso', 'Calle Marina 321');
CALL sp_client_create('55555555-5', 'Felipe', 'Torres', 'felipe.torres@email.cl', '+56955667788', 'Viña del Mar', 'Av. Libertad 987');
CALL sp_client_create('66666666-6', 'Camila', 'Díaz', 'camila.diaz@email.cl', '+56966778899', 'La Serena', 'Calle El Sol 654');
CALL sp_client_create('77777777-7', 'Nicolás', 'Silva', 'nicolas.silva@email.cl', '+56977889900', 'Antofagasta', 'Av. Norte 321');
CALL sp_client_create('88888888-8', 'Valentina', 'Morales', 'valentina.morales@email.cl', '+56988990011', 'Temuco', 'Calle Sur 123');
CALL sp_client_create('99999999-9', 'Tomás', 'Herrera', 'tomas.herrera@email.cl', '+56999001122', 'Chillán', 'Av. Central 456');
CALL sp_client_create('10101010-1', 'Isabella', 'Castillo', 'isabella.castillo@email.cl', '+56910111213', 'Puerto Montt', 'Calle Austral 321');
CALL sp_client_create('12121212-1', 'Diego', 'Fuentes', 'diego.fuentes@email.cl', '+56912131415', 'Rancagua', 'Av. Los Héroes 987');
CALL sp_client_create('13131313-1', 'Francisca', 'Espinoza', 'francisca.espinoza@email.cl', '+56913141516', 'Iquique', 'Calle Norte 654');
CALL sp_client_create('14141414-1', 'Matías', 'Cárdenas', 'matias.cardenas@email.cl', '+56914151617', 'Arica', 'Av. Pacífico 123');
CALL sp_client_create('15151515-1', 'Camila', 'Vargas', 'camila.vargas@email.cl', '+56915161718', 'Valdivia', 'Calle Lluvia 321');
CALL sp_client_create('16161616-1', 'Sebastián', 'Riquelme', 'sebastian.riquelme@email.cl', '+56916171819', 'Punta Arenas', 'Av. Estrella 987');


