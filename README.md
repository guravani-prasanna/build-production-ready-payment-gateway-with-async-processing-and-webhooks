# Build Production-Ready Payment Gateway with Async Processing and Webhooks

## Project Description
Building on your payment gateway core, you will now transform it into a production-ready system by implementing asynchronous job processing, webhook delivery with retry mechanisms, embeddable JavaScript SDK, and refund management.  

This deliverable focuses on architectural patterns that enable scalability and reliability in real-world payment systems.

You'll learn to:
- Use message queues (Redis + Bull/Celery) for background job processing
- Implement event-driven architecture through webhooks with HMAC signature verification
- Build cross-origin embeddable widgets
- Handle idempotent API operations
- Manage complex retry logic with exponential backoff  

These are advanced patterns used by companies like Stripe, Razorpay, and PayPal. Completing this project demonstrates your ability to build resilient, scalable systems capable of handling real production workloads—a skill that distinguishes senior engineers from junior developers.

## Technologies Used
- Node.js
- Docker
- Spring Boot
- Java
- PostgreSQL
- Python

## Prerequisites
**Check Node & npm**

```bash
node -v
npm -v
Install Redis (required for async jobs & webhooks)

Option A: Redis via Docker (recommended)

docker --version
docker run -d -p 6379:6379 --name redis redis


Check Redis:

docker ps


Option B: Redis for Windows (manual)

If already installed:

redis-server

Backend Setup

1️⃣ Go to your backend folder:

cd backend


2️⃣ Install dependencies:

npm install


3️⃣ Environment variables

Create .env file:

copy .env.example .env


Example .env:

PORT=8000
DATABASE_URL=postgres://postgres:password@localhost:5432/payment_gateway
REDIS_URL=redis://127.0.0.1:6379
WEBHOOK_SECRET=whsec_test_123
NODE_ENV=development


4️⃣ Database Setup

PostgreSQL:

psql -U postgres
CREATE DATABASE payment_gateway;


Run migrations (if using Sequelize / Prisma / Knex):

npm run migrate


Seed data (optional):

npm run seed

Start Services

▶️ Start API server

npm run dev
# or
npm start


Expected output:

Server running on http://localhost:8000
Redis connected
Database connected


▶️ Start background workers (separate terminal)

npm run worker


This processes:

Payment jobs

Refund jobs

Webhook retries

Example log:

Worker started
Processing payment job...
Processing webhook retry...

Verify System Health
curl http://localhost:8000/health


Expected response:

{
  "status": "healthy",
  "database": "connected",
  "redis": "connected"
}

Test Payment Creation (Async)
curl -X POST http://localhost:8000/api/payments \
  -H "Content-Type: application/json" \
  -H "Idempotency-Key: pay_123" \
  -d '{"amount":1000,"currency":"INR"}'

Run Webhook Delivery Test

Expose localhost using ngrok:

ngrok http 9000


Update webhook URL in dashboard:

https://xxxx.ngrok.io/webhook


Webhook retries are handled automatically via Redis queue.

Load JavaScript SDK Locally

Include in your frontend HTML:

<script src="http://localhost:8000/sdk/payment.js"></script>

Frontend Setup
cd frontend
npm install
npm run dev