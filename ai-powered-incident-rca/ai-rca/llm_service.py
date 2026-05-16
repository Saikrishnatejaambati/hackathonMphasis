from langchain_openai import ChatOpenAI

llm = ChatOpenAI(
    api_key="",
    base_url="https://api.groq.com/openai/v1",
    model="llama-3.1-8b-instant"
)

def analyze_incident(logs):

    prompt = f"""
    You are an expert Site Reliability Engineer.

    Analyze the logs below.

    Return:
    1. Root Cause
    2. Impact
    3. Recommendation

    Logs:
    {logs}
    """

    response = llm.invoke(prompt)

    return response.content

def run_agent(role, context):

    prompt = f"""
    You are acting as: {role}

    Analyze the operational context below based on your specialized responsibility.

    Keep the response concise and technical.

    Context:
    {context}
    """

    response = llm.invoke(prompt)

    return response.content
