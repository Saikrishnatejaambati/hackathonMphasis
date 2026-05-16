# from typing import TypedDict
# from langgraph.graph import StateGraph, END

# from agents import log_agent, rca_agent


# # print("langgraph imported")

# # app = "working"
# class IncidentState(TypedDict):
#     query: str
#     logs: str
#     analysis: str


# workflow = StateGraph(IncidentState)

# workflow.add_node("log_agent", log_agent)
# workflow.add_node("rca_agent", rca_agent)

# workflow.set_entry_point("log_agent")

# workflow.add_edge("log_agent", "rca_agent")
# workflow.add_edge("rca_agent", END)

# app = workflow.compile()
# # print("working")




from typing import TypedDict
from langgraph.graph import StateGraph, END

from agents import (
    log_agent,
    metrics_agent,
    alert_agent,
    rca_agent,
    summary_agent
)


class IncidentState(TypedDict):
    query: str
    logs: str
    metrics: str
    alerts: str
    analysis: str
    summary: str


workflow = StateGraph(IncidentState)

workflow.add_node("log_agent", log_agent)
workflow.add_node("metrics_agent", metrics_agent)
workflow.add_node("alert_agent", alert_agent)
workflow.add_node("rca_agent", rca_agent)
workflow.add_node("summary_agent", summary_agent)

workflow.set_entry_point("log_agent")

workflow.add_edge("log_agent", "metrics_agent")
workflow.add_edge("metrics_agent", "alert_agent")
workflow.add_edge("alert_agent", "rca_agent")
workflow.add_edge("rca_agent", "summary_agent")
workflow.add_edge("summary_agent", END)

app = workflow.compile()