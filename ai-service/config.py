import os
from dotenv import load_dotenv

load_dotenv()

GEMINI_API_KEY = os.getenv("GEMINI_API_KEY")

GEMINI_PRIMARY_MODEL = os.getenv(
    "GEMINI_PRIMARY_MODEL",
    "gemini-3.5-flash"
)

GEMINI_FALLBACK_MODEL = os.getenv(
    "GEMINI_FALLBACK_MODEL", ""
)

AI_MAX_RETRIES = int(
    os.getenv("AI_MAX_RETRIES", "2")
)

AI_RETRY_DELAY = float(
    os.getenv("AI_RETRY_DELAY", "2")
)

# Backward compatibility
GEMINI_MODEL = GEMINI_PRIMARY_MODEL