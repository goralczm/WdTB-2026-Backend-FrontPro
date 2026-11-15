-- Dane startowe aplikacji. Tabele tworzy Hibernate z encji, a ten plik Spring Boot uruchamia zaraz potem.
-- LAB 01: dopiszcie tu konta wszystkich osób z zespołu (reguła R1.03).
-- LAB 02: dopiszcie dane do swoich tabel (kolejność: najpierw tabele, na które wskazują klucze obce).
insert into user_account (email, display_name, role, created_at) values
    ('s026169@student.wroclaw.merito.pl',   'Maciej',   'ADMIN',    current_timestamp),
    ('wrx82208@student.wroclaw.merito.pl',  'Olaf',  'USER',    current_timestamp),
    ('d123456@student.wroclaw.merito.pl',       'Dummy', 'USER', current_timestamp);

-- LAB 01: Wasze konta (zmieńcie na swoje dane, rola USER)
-- insert into user_account (email, display_name, role, created_at) values
--     ('imie.nazwisko@student.merito.pl', 'Imię', 'USER', current_timestamp);

-- ===== LAB 02 · room =====
insert into room (number, floor, capacity, price_per_night, status) values
    ('101', 1, 2, 250.00, 'AVAILABLE'),
    ('102', 1, 1, 180.00, 'OCCUPIED'),
    ('201', 2, 4, 420.00, 'CLEANING'),
    ('305', 3, 2, 300.00, 'OUT_OF_SERVICE');

-- ===== LAB 02 · guest =====
insert into guest (first_name, last_name, email, phone, street, city, postal_code, country) values
    ('Anna', 'Kowalska', 'anna.kowalska@example.com', '123456788', 'Ruska 12', 'Wrocław', '50-079', 'Polska'),
    ('Jan', 'Nowak', 'jan.nowak@example.com', '123456789',   'Miła 2', 'Wrocław', '50-300', 'Polska'),
    ('Ewa', 'Wiśniewska', 'ewa.wisniewska@example.com', '123456790', 'Świdnicka 3/4', 'Wrocław', '50-066', 'Polska');

-- ===== LAB 02 · reservation =====
insert into reservation (check_in, check_out, guests_count, total_price, status, created_at) values
    ('2026-11-20', '2026-11-23', 2, 750.00, 'CANCELLED', '2026-11-01 10:15:00'),
    ('2026-11-14', '2026-11-16', 1, 360.00, 'CHECKED_IN', '2026-11-05 14:30:00'),
    ('2026-12-24', '2026-12-27', 4, 1260.00, 'PENDING', '2026-11-10 09:00:00');
