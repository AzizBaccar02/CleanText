from fastapi import FastAPI
from pydantic import BaseModel
import joblib

app = FastAPI()

# Charger le modele entaine
model = joblib.load("toxic_model.joblib")

class TextRequest(BaseModel):
    text: str

class PredictionResponse(BaseModel):
    clean: bool
    probability_toxic: float

@app.post("/predict", response_model=PredictionResponse)
def predict(req: TextRequest):
    text = req.text

    # predict_proba retourne [p_class0, p_class1]
    proba = model.predict_proba([text])[0]
    p_toxic = float(proba[1]) # proba que ce soit toxic

    # seuil : 0.5 = tu peux changer
    clean = p_toxic < 0.5

    return PredictionResponse(
        clean = clean,
        probability_toxic = p_toxic
    )