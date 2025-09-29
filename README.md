# 🚀 Exploring Apache Kafka with Spring Boot (Producer & Consumer)

Exploring the basics of **Apache Kafka** and a **Spring Boot project** where a Producer and multiple Consumers run on different ports, communicating through Kafka.

---

## 📌 Kafka Architecture Overview

Kafka is a **distributed streaming platform**.  

- **Producer** → sends messages to a **topic**.  
- **Broker** → stores topic data in partitions and replicates for fault tolerance.  
- **Consumers** → read messages from topics, individually or in consumer groups.  

### **High-Level Flow**
Producer (Port: 8081) --> Kafka Broker (Topic Partitions) --> Consumer 1 (Port: 8082)
Consumer 2 (Port: 8083)



---

## 🔑 7. Common Kafka Commands

### 1️⃣ Start Kafka Broker
```bash
bin/kafka-server-start.sh config/server.properties
2️⃣ Create Topic
bin/kafka-topics.sh --create --topic my-topic --bootstrap-server localhost:9092 --partitions 3 --replication-factor 2
3️⃣ List Topics

bin/kafka-topics.sh --list --bootstrap-server localhost:9092
4️⃣ Produce Message (Console)

bin/kafka-console-producer.sh --topic my-topic --bootstrap-server localhost:9092
5️⃣ Consume Message (Console)

bin/kafka-console-consumer.sh --topic my-topic --from-beginning --bootstrap-server localhost:9092
⚡ Spring Boot + Kafka Project Setup
This repository contains a Spring Boot Producer and multiple Consumers.

Producer Service (Port: 8081) → Publishes messages to Kafka topic my-topic.

Consumer Service 1 (Port: 8082) → Subscribes to my-topic.

Consumer Service 2 (Port: 8083) → Subscribes to my-topic.

🧪 Testing with Postman

Start Zookeeper (if Kafka < 3.x):

bin/zookeeper-server-start.sh config/zookeeper.properties


Start Kafka Broker:

bin/kafka-server-start.sh config/server.properties


Run Producer Service (Port: 8081):

mvn spring-boot:run


Run Consumer Service 1 (Port: 8082):

mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8082"


Run Consumer Service 2 (Port: 8083):

mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8083"


Send Message via Postman

Endpoint: http://localhost:8081/send

Method: GET or POST

Response: "Message sent to Kafka!"

Observe Consumers

Consumer 1 (8082) will log received message.

Consumer 2 (8083) will log received message.

🏗️ Architecture Diagram (Conceptual)
[ Postman ] ---> [ Producer Service (8081) ] ---> [ Kafka Broker ]
                                                       |
                                                       v
                                +-----------------+          +-----------------+
                                | Consumer 1      |          | Consumer 2      |
                                | (Port: 8082)    |          | (Port: 8083)    |
                                +-----------------+          +-----------------+
