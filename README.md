# Ad Click Aggregator

Spring Boot project with Kafka, Redis, and Postgres for high-scale ad click tracking.

## Features
- Ingest ad clicks via REST API
- Asynchronous processing using Kafka
- Real-time counters in Redis
- Supports multi-region clicks

## Tech Stack
- Java Spring Boot
- Apache Kafka
- Redis
- Postgres
- k6 for load testing

| Metric                        | With Kafka                                   | Without Kafka                     | Observation                                                                        |
| ----------------------------- | -------------------------------------------- | --------------------------------- | ---------------------------------------------------------------------------------- |
| **Total Requests**            | 246,701                                      | 236,527                           | Slightly fewer requests without Kafka due to synchronous writes slowing throughput |
| **Requests per Second (RPS)** | 2,168                                        | 2,096                             | Kafka pipeline handles slightly higher throughput                                  |
| **Average Response Time**     | 1.66 ms                                      | 2.84 ms                           | Direct DB writes increase latency                                                  |
| **Median (p50)**              | 1.23 ms                                      | 2.47 ms                           | Same trend as average                                                              |
| **95th Percentile (p95)**     | 3.47 ms                                      | 4.33 ms                           | Kafka reduces tail latency                                                         |
| **Maximum Response Time**     | 280 ms                                       | 450 ms                            | Higher spikes without Kafka                                                        |
| **Success Rate**              | 100%                                         | 100%                              | Both approaches handled all requests successfully                                  |
| **API Writes**                | Asynchronous (Kafka → Consumer → Redis + DB) | Synchronous (Direct → Redis + DB) | Kafka decouples ingestion from persistence                                         |
| **Scalability under load**    | Higher                                       | Moderate                          | Direct writes can bottleneck at DB under high traffic                              |

