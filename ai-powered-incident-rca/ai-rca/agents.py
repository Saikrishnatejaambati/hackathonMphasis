from rag import (
    retrieve_logs,
    retrieve_metrics,
    retrieve_alerts
)

from llm_service import (
    analyze_incident,
    run_agent
)


def log_agent(state):

    print("\n========== LOG AGENT ==========")

    query = state["query"]

    logs = retrieve_logs(query)

    print(logs)

    return {
        "logs": logs
    }


def metrics_agent(state):

    print("\n========== METRICS AGENT ==========")

    query = state["query"]

    metrics = retrieve_metrics(query)

    print(metrics)

    metrics_analysis = run_agent(
        "Infrastructure Metrics Analysis Agent",
        metrics
    )

    print(metrics_analysis)

    return {
        "metrics": metrics_analysis
    }


def alert_agent(state):

    print("\n========== ALERT AGENT ==========")

    query = state["query"]

    alerts = retrieve_alerts(query)

    print(alerts)

    alert_analysis = run_agent(
        "Alert Correlation Agent",
        alerts
    )

    print(alert_analysis)

    return {
        "alerts": alert_analysis
    }


def rca_agent(state):

    print("\n========== RCA AGENT ==========")

    combined_context = f"""
    LOGS:
    {state['logs']}

    METRICS:
    {state['metrics']}

    ALERTS:
    {state['alerts']}
    """

    analysis = analyze_incident(combined_context)

    print(analysis)

    return {
        "analysis": analysis
    }


def summary_agent(state):

    print("\n========== SUMMARY AGENT ==========")

    summary_context = f"""
    Query:
    {state['query']}

    RCA:
    {state['analysis']}
    """

    summary = run_agent(
        "Executive Incident Summary Agent",
        summary_context
    )

    print(summary)

    return {
        "summary": summary
    }