from fastapi import FastAPI
from pydantic import BaseModel

from graph import app as graph_app

app = FastAPI()

class IncidentRequest(BaseModel):
    query: str

@app.post("/analyze")
def analyze(req: IncidentRequest):

    result = graph_app.invoke({
        "query": req.query
    })

    return {
        "summary": result["summary"]
    }