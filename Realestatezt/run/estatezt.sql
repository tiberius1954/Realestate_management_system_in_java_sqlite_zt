BEGIN TRANSACTION;
CREATE TABLE IF NOT EXISTS "cities" (
	"cid"	INTEGER,
	"name"	TEXT,
	PRIMARY KEY("cid" AUTOINCREMENT)
);
CREATE TABLE IF NOT EXISTS "countries" (
	"coid"	TEXT NOT NULL,
	"countryname"	TEXT NOT NULL,
	"code"	TEXT DEFAULT NULL,
	PRIMARY KEY("coid")
);
CREATE TABLE IF NOT EXISTS "properties" (
	"PID"	INTEGER NOT NULL,
	"prid"	INTEGER,
	"title"	TEXT,
	"uid"	INTEGER,
	"area"	NUMERIC,
	"price"	NUMERIC,
	"country"	TEXT,
	"cid"	INTEGER,
	"street"	TEXT,
	"postcode"	BLOB,
	"room"	INTEGER,
	"bathroom"	TEXT,
	"balcony"	INTEGER,
	"pool"	INTEGER,
	"garage"	INTEGER,
	"fireplace"	INTEGER,
	"kitchen"	INTEGER,
	"sid"	INTEGER,
	"age"	TEXT,
	"listing_date"	TEXT,
	"description"	TEXT,
	"category"	TEXT,
	PRIMARY KEY("PID" AUTOINCREMENT)
);
CREATE TABLE IF NOT EXISTS "propertytype" (
	"prid"	INTEGER NOT NULL,
	"name"	TEXT NOT NULL,
	"description"	TEXT,
	PRIMARY KEY("prid" AUTOINCREMENT)
);
CREATE TABLE IF NOT EXISTS "status" (
	"sid"	INTEGER,
	"name"	TEXT,
	PRIMARY KEY("sid" AUTOINCREMENT)
);
CREATE TABLE IF NOT EXISTS "towns" (
	"twid"	INTEGER NOT NULL,
	"name"	TEXT,
	"postcode"	TEXT,
	PRIMARY KEY("twid" AUTOINCREMENT)
);
CREATE TABLE IF NOT EXISTS "transactions" (
	"tid"	INTEGER,
	"date"	INTEGER,
	"pid"	INTEGER,
	"trans_type"	TEXT,
	"uidb"	INTEGER,
	"uids"	INTEGER,
	"price"	NUMERIC,
	PRIMARY KEY("tid" AUTOINCREMENT)
);
CREATE TABLE IF NOT EXISTS "users" (
	"uid"	INTEGER NOT NULL,
	"fname"	TEXT NOT NULL,
	"lname"	TEXT NOT NULL,
	"phone"	TEXT,
	"email"	TEXT,
	"country"	TEXT,
	"cid"	INTEGER,
	"street"	TEXT,
	"postcode"	INTEGER,
	"role"	TEXT,
	PRIMARY KEY("uid" AUTOINCREMENT)
);
INSERT INTO "cities" ("cid","name") VALUES (4,'Budapest');
INSERT INTO "cities" ("cid","name") VALUES (5,'London');
INSERT INTO "cities" ("cid","name") VALUES (9,'Paris');
INSERT INTO "cities" ("cid","name") VALUES (13,'San Jose CA');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('AFG','Afghanistan','AF');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ALA','Åland','AX');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ALB','Albania','AL');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('DZA','Algeria','DZ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ASM','American Samoa','AS');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('AND','Andorra','AD');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('AGO','Angola','AO');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('AIA','Anguilla','AI');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ATA','Antarctica','AQ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ATG','Antigua and Barbuda','AG');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ARG','Argentina','AR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ARM','Armenia','AM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ABW','Aruba','AW');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('AUS','Australia','AU');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('AUT','Austria','AT');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('AZE','Azerbaijan','AZ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BHS','Bahamas','BS');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BHR','Bahrain','BH');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BGD','Bangladesh','BD');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BRB','Barbados','BB');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BLR','Belarus','BY');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BEL','Belgium','BE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BLZ','Belize','BZ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BEN','Benin','BJ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BMU','Bermuda','BM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BTN','Bhutan','BT');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BOL','Bolivia','BO');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BES','Bonaire','BQ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BIH','Bosnia and Herzegovina','BA');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BWA','Botswana','BW');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BVT','Bouvet Island','BV');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BRA','Brazil','BR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('IOT','British Indian Ocean Territory','IO');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('VGB','British Virgin Islands','VG');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BRN','Brunei','BN');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BGR','Bulgaria','BG');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BFA','Burkina Faso','BF');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BDI','Burundi','BI');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('KHM','Cambodia','KH');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CMR','Cameroon','CM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CAN','Canada','CA');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CPV','Cape Verde','CV');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CYM','Cayman Islands','KY');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CAF','Central African Republic','CF');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TCD','Chad','TD');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CHL','Chile','CL');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CHN','China','CN');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CXR','Christmas Island','CX');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CCK','Cocos [Keeling] Islands','CC');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('COL','Colombia','CO');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('COM','Comoros','KM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('COK','Cook Islands','CK');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CRI','Costa Rica','CR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('HRV','Croatia','HR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CUB','Cuba','CU');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CUW','Curacao','CW');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CYP','Cyprus','CY');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CZE','Czech Republic','CZ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('COD','Democratic Republic of the Congo','CD');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('DNK','Denmark','DK');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('DJI','Djibouti','DJ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('DMA','Dominica','DM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('DOM','Dominican Republic','DO');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TLS','East Timor','TL');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ECU','Ecuador','EC');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('EGY','Egypt','EG');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SLV','El Salvador','SV');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GNQ','Equatorial Guinea','GQ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ERI','Eritrea','ER');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('EST','Estonia','EE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ETH','Ethiopia','ET');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('FLK','Falkland Islands','FK');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('FRO','Faroe Islands','FO');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('FJI','Fiji','FJ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('FIN','Finland','FI');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('FRA','France','FR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GUF','French Guiana','GF');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('PYF','French Polynesia','PF');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ATF','French Southern Territories','TF');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GAB','Gabon','GA');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GMB','Gambia','GM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GEO','Georgia','GE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('DEU','Germany','DE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GHA','Ghana','GH');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GIB','Gibraltar','GI');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GRC','Greece','GR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GRL','Greenland','GL');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GRD','Grenada','GD');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GLP','Guadeloupe','GP');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GUM','Guam','GU');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GTM','Guatemala','GT');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GGY','Guernsey','GG');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GIN','Guinea','GN');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GNB','Guinea-Bissau','GW');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GUY','Guyana','GY');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('HTI','Haiti','HT');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('HMD','Heard Island and McDonald Islands','HM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('HND','Honduras','HN');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('HKG','Hong Kong','HK');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('HUN','Hungary','HU');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ISL','Iceland','IS');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('IND','India','IN');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('IDN','Indonesia','ID');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('IRN','Iran','IR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('IRQ','Iraq','IQ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('IRL','Ireland','IE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('IMN','Isle of Man','IM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ISR','Israel','IL');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ITA','Italy','IT');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CIV','Ivory Coast','CI');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('JAM','Jamaica','JM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('JPN','Japan','JP');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('JEY','Jersey','JE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('JOR','Jordan','JO');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('KAZ','Kazakhstan','KZ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('KEN','Kenya','KE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('KIR','Kiribati','KI');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('XKX','Kosovo','XK');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('KWT','Kuwait','KW');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('KGZ','Kyrgyzstan','KG');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('LAO','Laos','LA');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('LVA','Latvia','LV');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('LBN','Lebanon','LB');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('LSO','Lesotho','LS');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('LBR','Liberia','LR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('LBY','Libya','LY');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('LIE','Liechtenstein','LI');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('LTU','Lithuania','LT');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('LUX','Luxembourg','LU');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MAC','Macao','MO');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MKD','Macedonia','MK');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MDG','Madagascar','MG');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MWI','Malawi','MW');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MYS','Malaysia','MY');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MDV','Maldives','MV');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MLI','Mali','ML');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MLT','Malta','MT');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MHL','Marshall Islands','MH');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MTQ','Martinique','MQ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MRT','Mauritania','MR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MUS','Mauritius','MU');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MYT','Mayotte','YT');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MEX','Mexico','MX');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('FSM','Micronesia','FM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MDA','Moldova','MD');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MCO','Monaco','MC');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MNG','Mongolia','MN');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MNE','Montenegro','ME');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MSR','Montserrat','MS');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MAR','Morocco','MA');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MOZ','Mozambique','MZ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MMR','Myanmar [Burma]','MM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('NAM','Namibia','NA');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('NRU','Nauru','NR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('NPL','Nepal','NP');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('NLD','Netherlands','NL');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('NCL','New Caledonia','NC');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('NZL','New Zealand','NZ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('NIC','Nicaragua','NI');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('NER','Niger','NE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('NGA','Nigeria','NG');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('NIU','Niue','NU');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('NFK','Norfolk Island','NF');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('PRK','North Korea','KP');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MNP','Northern Mariana Islands','MP');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('NOR','Norway','NO');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('OMN','Oman','OM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('PAK','Pakistan','PK');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('PLW','Palau','PW');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('PSE','Palestine','PS');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('PAN','Panama','PA');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('PNG','Papua New Guinea','PG');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('PRY','Paraguay','PY');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('PER','Peru','PE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('PHL','Philippines','PH');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('PCN','Pitcairn Islands','PN');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('POL','Poland','PL');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('PRT','Portugal','PT');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('PRI','Puerto Rico','PR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('QAT','Qatar','QA');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('COG','Republic of the Congo','CG');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('REU','Réunion','RE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ROU','Romania','RO');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('RUS','Russia','RU');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('RWA','Rwanda','RW');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('BLM','Saint Barthélemy','BL');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SHN','Saint Helena','SH');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('KNA','Saint Kitts and Nevis','KN');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('LCA','Saint Lucia','LC');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('MAF','Saint Martin','MF');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SPM','Saint Pierre and Miquelon','PM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('VCT','Saint Vincent and the Grenadines','VC');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('WSM','Samoa','WS');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SMR','San Marino','SM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('STP','São Tomé and Príncipe','ST');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SAU','Saudi Arabia','SA');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SEN','Senegal','SN');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SRB','Serbia','RS');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SYC','Seychelles','SC');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SLE','Sierra Leone','SL');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SGP','Singapore','SG');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SXM','Sint Maarten','SX');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SVK','Slovakia','SK');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SVN','Slovenia','SI');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SLB','Solomon Islands','SB');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SOM','Somalia','SO');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ZAF','South Africa','ZA');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SGS','South Georgia and the South Sandwich Islands','GS');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('KOR','South Korea','KR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SSD','South Sudan','SS');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ESP','Spain','ES');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('LKA','Sri Lanka','LK');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SDN','Sudan','SD');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SUR','Suriname','SR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SJM','Svalbard and Jan Mayen','SJ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SWZ','Swaziland','SZ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SWE','Sweden','SE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('CHE','Switzerland','CH');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('SYR','Syria','SY');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TWN','Taiwan','TW');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TJK','Tajikistan','TJ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TZA','Tanzania','TZ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('THA','Thailand','TH');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TGO','Togo','TG');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TKL','Tokelau','TK');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TON','Tonga','TO');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TTO','Trinidad and Tobago','TT');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TUN','Tunisia','TN');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TUR','Turkey','TR');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TKM','Turkmenistan','TM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TCA','Turks and Caicos Islands','TC');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('TUV','Tuvalu','TV');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('UMI','U.S. Minor Outlying Islands','UM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('VIR','U.S. Virgin Islands','VI');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('UGA','Uganda','UG');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('UKR','Ukraine','UA');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ARE','United Arab Emirates','AE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('GBR','United Kingdom','GB');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('USA','United States','US');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('URY','Uruguay','UY');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('UZB','Uzbekistan','UZ');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('VUT','Vanuatu','VU');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('VAT','Vatican City','VA');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('VEN','Venezuela','VE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('VNM','Vietnam','VN');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('WLF','Wallis and Futuna','WF');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ESH','Western Sahara','EH');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('YEM','Yemen','YE');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ZMB','Zambia','ZM');
INSERT INTO "countries" ("coid","countryname","code") VALUES ('ZWE','Zimbabwe','ZW');
INSERT INTO "properties" ("PID","prid","title","uid","area","price","country","cid","street","postcode","room","bathroom","balcony","pool","garage","fireplace","kitchen","sid","age","listing_date","description","category") VALUES (8,2,'Simple flat',8,55,10000,'Hungary',4,'V. ker. Strauss street 4.','1212',2,'1',1,0,0,0,1,1,'23','2025-11-12','Very good condition.','Sale');
INSERT INTO "properties" ("PID","prid","title","uid","area","price","country","cid","street","postcode","room","bathroom","balcony","pool","garage","fireplace","kitchen","sid","age","listing_date","description","category") VALUES (9,2,'Flat near Center',9,67,15000,'Hungary',4,'X. ker hadn jozef street 2.','1333',3,'1',1,0,0,0,1,1,'15','2025-01-01','Near Danube .','Sale');
INSERT INTO "propertytype" ("prid","name","description") VALUES (1,'Apartment',NULL);
INSERT INTO "propertytype" ("prid","name","description") VALUES (2,'Flat',NULL);
INSERT INTO "propertytype" ("prid","name","description") VALUES (3,'Bungalow',NULL);
INSERT INTO "propertytype" ("prid","name","description") VALUES (4,'Farmhouse',NULL);
INSERT INTO "propertytype" ("prid","name","description") VALUES (5,'Villa',NULL);
INSERT INTO "propertytype" ("prid","name","description") VALUES (6,'House',NULL);
INSERT INTO "propertytype" ("prid","name","description") VALUES (7,'Castle',NULL);
INSERT INTO "propertytype" ("prid","name","description") VALUES (8,'Weekend house',NULL);
INSERT INTO "propertytype" ("prid","name","description") VALUES (9,'Garage',NULL);
INSERT INTO "propertytype" ("prid","name","description") VALUES (10,'Family house',NULL);
INSERT INTO "status" ("sid","name") VALUES (1,'Available');
INSERT INTO "status" ("sid","name") VALUES (2,'Sold');
INSERT INTO "status" ("sid","name") VALUES (3,'Rented');
INSERT INTO "status" ("sid","name") VALUES (4,'Unsold');
INSERT INTO "users" ("uid","fname","lname","phone","email","country","cid","street","postcode","role") VALUES (7,'Homerus','Dommerque','34 2555- 1111','agent@email.com','Afghanistan',13,'1147 Zurich Court',95131,'Agent');
INSERT INTO "users" ("uid","fname","lname","phone","email","country","cid","street","postcode","role") VALUES (8,'Jozef ','Ferenczy','06 20 666 7654','jozef.ferenczy@gmail.com','Afghanistan',4,'XII ker. Petofi sandor street 9.',1012,'Owner');
INSERT INTO "users" ("uid","fname","lname","phone","email","country","cid","street","postcode","role") VALUES (9,'Janus','Pannonius','06 355255 22','janus123@email.com','Afghanistan',4,'X. ker. szabadsag ut 15.',1200,'Owner');
INSERT INTO "users" ("uid","fname","lname","phone","email","country","cid","street","postcode","role") VALUES (10,'Tomas','Csala','06 2343 333 ','csoma23334@gmail.com','Hungary',4,'III. ker. kossuth utca 24.',1240,'Buyer');
COMMIT;
