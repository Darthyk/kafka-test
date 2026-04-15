Two modules - Payment and Cashback.

Payment module has service with processPayment method which called by REST controller.
processPayment saves provided data to DB and also saves event related data to DB.
We generate unique UUID for each event and use it as key for Kafka message.
Scheduler once in 5 seconds checks event related table with event status CREATED and sends messages to Kafka topic payment-completed if any.
Events that successfully sent to Kafka update status to PUBLISHED.

Cashback module listen payment-completed topic.
If any message it checks processed_payment table is there any row with provided Kafka message key.
If row with provided Kafka message key exists we skip message processing.
In other case we save event data to processed_payment table.
