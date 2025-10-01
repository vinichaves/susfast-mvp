insert into professional (name, specialty, crm_cns, facility_id) values
 ('Dra. Ana Souza', 'Clínico Geral', 'CRM123', 1),
 ('Dr. Carlos Lima', 'Pediatria', 'CRM456', 1),
 ('Enf. Paula Silva', 'Enfermagem', 'CNS789', 2);

insert into schedule_slot (professional_id, facility_id, start_ts, end_ts, status) values
 (1, 1, '2025-09-30 09:00:00', '2025-09-30 09:20:00', 'AVAILABLE'),
 (1, 1, '2025-09-30 09:20:00', '2025-09-30 09:40:00', 'AVAILABLE'),
 (2, 1, '2025-10-01 10:00:00', '2025-10-01 10:20:00', 'AVAILABLE'),
 (2, 1, '2025-10-01 10:20:00', '2025-10-01 10:40:00', 'AVAILABLE'),
 (3, 2, '2025-10-02 14:00:00', '2025-10-02 14:20:00', 'AVAILABLE');
