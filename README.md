
```md
# Campus Event Service  
A Spring Boot microservice for managing campus events with full observability using Prometheus and Grafana, packaged with Docker, and deployable via Docker Compose or Kubernetes.

---

## 📛 Badges
![Java](https://img.shields.io/badge/Java-21-blue)  
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-brightgreen)  
![Docker](https://img.shields.io/badge/Docker-Ready-blue)  
![Prometheus](https://img.shields.io/badge/Monitoring-Prometheus-orange)  
![Grafana](https://img.shields.io/badge/Dashboard-Grafana-yellow)  

---

## 🚀 Features
- CRUD operations for campus event management  
- H2 database (default)  
- Spring Boot Actuator  
- Prometheus metrics via Micrometer  
- Grafana dashboards (JVM + service health)  
- Dockerized backend + monitoring stack  
- Kubernetes-ready manifests  

---

## 🛠️ Tech Stack
- Java 21  
- Spring Boot 3+  
- Spring JPA  
- H2 In-Memory DB  
- Actuator + Micrometer  
- Prometheus  
- Grafana  
- Docker  
- Kubernetes  

---

## 📁 Project Structure
```

campuseventservice/
│── src/
│── pom.xml
│── Dockerfile
│── prometheus.yml
│── docker-compose.yml
│── k8s/
│     ├── deployment.yaml
│     ├── service.yaml
│     ├── servicemonitor.yaml
│── README.md

```

---

## 🏗️ Architecture Diagram

```

```
         ┌───────────────────────┐
         │   Campus Event API     │
         │  (Spring Boot, 9090)   │
         └───────────┬───────────┘
                     │ exposes /actuator/prometheus
                     ▼
            ┌───────────────────┐
            │   Prometheus      │
            │ (Scrapes metrics) │
            └──────────┬────────┘
                       ▼
            ┌───────────────────┐
            │     Grafana       │
            │ (Dashboards UI)   │
            └───────────────────┘
```


## 📦 API Testing

### Create Event

```http
POST /events
```

### Get All Events

```http
GET /events
```

---

## 📄 License

This project is created for backend learning, DevOps deployment, and observability practice.

---

## 👩‍💻 Author

**Shivani Pathak**
Backend Developer | DevOps Enthusiast | Cloud | Monitoring


