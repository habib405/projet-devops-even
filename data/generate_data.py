import pandas as pd
from faker import Faker
import random

fake = Faker()

def generate_data(n=50000):
    records = []
    for _ in range(n):
        # 99% de chances d'être un comportement normal
        is_fraud = random.random() < 0.01 
        
        record = {
            "timestamp": fake.date_time_this_month(),
            "user_id": fake.uuid4(),
            "amount": random.randint(10, 500),
            "ip": fake.ipv4(),
            "is_bot_suspicion": 1 if is_fraud else 0
        }
        
        # Si c'est une fraude simulée, on écrase avec des valeurs extrêmes
        if is_fraud:
            record["amount"] = 9999 
            record["timestamp"] = "2026-02-20 10:00:01" # Même heure pour tous les fraudeurs
            
        records.append(record)
    return pd.DataFrame(records)

df = generate_data()
df.to_csv("transactions_sprint1.csv", index=False)