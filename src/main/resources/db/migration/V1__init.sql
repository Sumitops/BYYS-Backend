create table if not exists app_user (
    id bigserial primary key,
    phone varchar(32) not null unique,
    referral_code varchar(16) not null unique,
    referred_by_code varchar(16),
    full_name varchar(128),
    created_at timestamptz not null default now()
);

create table if not exists referral_event (
    id bigserial primary key,
    referrer_user_id bigint not null references app_user(id),
    referred_user_id bigint references app_user(id),
    event_type varchar(32) not null,
    occurred_at timestamptz not null default now()
);

create index if not exists idx_referral_event_referrer_time on referral_event(referrer_user_id, occurred_at desc);

