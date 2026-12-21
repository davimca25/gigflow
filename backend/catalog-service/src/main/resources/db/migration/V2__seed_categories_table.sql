INSERT INTO categories (id, name, slug, created_at, updated_at)
VALUES (gen_random_uuid(), 'ERP', 'erp', now(), now()),
       (gen_random_uuid(), 'Conciliação bancária', 'conciliacao-bancaria', now(), now()),
       (gen_random_uuid(), 'Cobrança', 'cobranca', now(), now()),
       (gen_random_uuid(), 'Emissão fiscal', 'emissao-fiscal', now(), now()),
       (gen_random_uuid(), 'BPO financeiro', 'bpo-financeiro', now(), now());