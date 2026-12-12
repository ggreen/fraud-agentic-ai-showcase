curl -X 'POST' \
  'http://localhost:8555/activities' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{
  "id" :  "SM1",
  "account" : "imani",
  "icon" : "fa-credit-card",
  "time" : "12:00:00 AM",
  "activity" : "Payment $1.00 | account: ACC_4410 | terminal_id: TERM_9 | merchant_id: MERCH_5555"
}'
curl -X 'POST' \
  'http://localhost:8555/activities' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{
  "id" :  "SM2",
  "account" : "imani",
  "icon" : "fa-credit-card",
  "time" : "12:00:15 AM",
  "activity" : "Payment $1.00 | account: ACC_4410 | terminal_id: TERM_10 | merchant_id: MERCH_5555"
}'

curl -X 'POST' \
  'http://localhost:8555/activities' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{
  "id" :  "SM3",
  "account" : "imani",
  "icon" : "fa-credit-card",
  "time" : "12:00:30 AM",
  "activity" : "Payment $1.00 | account: ACC_4410 | terminal_id: TERM_11 | merchant_id: MERCH_5555"
}'
curl -X 'POST' \
  'http://localhost:8555/activities' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{
  "id" :  "SM4",
  "account" : "imani",
  "icon" : "fa-wallet",
  "time" : "12:01:30 AM",
  "activity" : "Payment $0.01 | account: ACC_4410 | terminal_id: TERM_11 | merchant_id: MERCH_5555"
}'


curl -X 'POST' \
  'http://localhost:8555/activities' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{ "id" : "SM70", "icon" : "fa-credit-card", "account" : "imani",
  "time" : "12:05:30 AM",
  "activity" : "Payment $0.51 | account: ACC_4410 | terminal_id: TERM_11 | merchant_id: MERCH_5555" }'

curl -X 'POST' \
  'http://localhost:8555/activities' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{ "id" : "SM71", "icon" : "fa-credit-card",  "account" : "imani", "time" :  "07:17 PM", "activity" : "type: SALE, pan: 4111XXXXXX1111, amount: 1000.01, date: ''1-7-2026 19:17:32'' terminal_id: TERM_88291, merchant_id: MERCH_5555" }'

curl -X 'POST' \
  'http://localhost:8555/activities' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{ "id" : "SM72", "icon" : "fa-wallet",  "account" : "imani", "time" : "07:19 PM", "activity" : "type: SALE, pan: 4111XXXXXX1111, amount: 1.01, date: ''1-7-2026 19:19:32'' terminal_id: TERM_88291, merchant_id: MERCH_55432"}'

curl -X 'POST' \
  'http://localhost:8555/activities' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{ "id" : "SM73", "icon" : "fa-credit-card",  "account" : "imani", "time" : "07:17 PM", "activity" : "type: SALE, pan: 4111XXXXXX1111, amount: 0.01, date: ''1-7-2026 19:17:32'' terminal_id: TERM_88291, merchant_id: MERCH_55432" }'

curl -X 'POST' \
  'http://localhost:8555/activities' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{ "id" : "SM74", "icon" : "fa-credit-card",  "account" : "imani", "time" : "07:19 PM", "activity" : "type: SALE, pan: 4111XXXXXX1111, amount: 1.01, date: ''1-7-2026 19:19:32'' terminal_id: TERM_88291, merchant_id: MERCH_55432" }'

curl -X 'POST' \
  'http://localhost:8555/activities' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{ "id" : "SM75", "icon" : "fa-credit-card",  "account" : "imani", "time" :  "07:20 PM", "activity" : "type: SALE, pan: 4111XXXXXX1111, amount: 5.01, date: ''1-7-2026 19:20:32'' terminal_id: TERM_88291, merchant_id: MERCH_5555" }'

curl -X 'POST' \
  'http://localhost:8555/activities' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{ "id" : "SM76", "icon" : "fa-credit-card",  "account" : "imani", "time" : "07:15 PM", "activity" : "type: SALE, pan: 4111XXXXXX1111, amount: 100.00, date: ''1-7-2026 19:12:34'' terminal_id: TERM_88291, merchant_id: MERCH_55432" }'