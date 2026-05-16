from langchain.schema import Document
from langchain_community.vectorstores import Chroma
from langchain_community.embeddings import HuggingFaceEmbeddings


embeddings = HuggingFaceEmbeddings(
    model_name="sentence-transformers/all-MiniLM-L6-v2"
)


def build_retriever(file_path, separator, db_path):

    with open(file_path, "r") as f:
        raw_text = f.read()

    chunks = raw_text.split(separator)

    documents = []

    for chunk in chunks:

        chunk = chunk.strip()

        if chunk:
            documents.append(
                Document(page_content=chunk)
            )

    db = Chroma.from_documents(
        documents,
        embeddings,
        persist_directory=db_path
    )

    return db.as_retriever(search_kwargs={"k": 1})


log_retriever = build_retriever(
    "data/incidents.txt",
    "=== INCIDENT ===",
    "./logs_db"
)

metrics_retriever = build_retriever(
    "data/metrics.txt",
    "=== METRICS ===",
    "./metrics_db"
)

alerts_retriever = build_retriever(
    "data/alerts.txt",
    "=== ALERT ===",
    "./alerts_db"
)


def retrieve_logs(query):

    results = log_retriever.invoke(query)

    return results[0].page_content


def retrieve_metrics(query):

    results = metrics_retriever.invoke(query)

    return results[0].page_content


def retrieve_alerts(query):

    results = alerts_retriever.invoke(query)

    return results[0].page_content