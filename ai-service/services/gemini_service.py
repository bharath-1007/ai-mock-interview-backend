import time
import random
import logging

from google import genai
from google.genai.errors import APIError

from config import (
    GEMINI_API_KEY,
    GEMINI_PRIMARY_MODEL,
    GEMINI_FALLBACK_MODEL,
    AI_MAX_RETRIES,
    AI_RETRY_DELAY
)

logger = logging.getLogger(__name__)

client = genai.Client(
    api_key=GEMINI_API_KEY
)

RETRYABLE_ERRORS = {429, 500, 502, 503, 504}


def generate_response(prompt: str):

    models = [GEMINI_PRIMARY_MODEL]

    if (
        GEMINI_FALLBACK_MODEL
        and GEMINI_FALLBACK_MODEL not in models
    ):
        models.append(GEMINI_FALLBACK_MODEL)

    last_error = None

    for model in models:

        for attempt in range(AI_MAX_RETRIES + 1):

            try:
                logger.info(
                    "Calling model: %s", model
                )

                response = client.models.generate_content(
                    model=model,
                    contents=prompt
                )

                # Token usage tracking
                usage = response.usage_metadata

                if usage:
                    logger.info(
                        "Model: %s | Input: %s | "
                        "Output: %s | Total: %s",
                        model,
                        usage.prompt_token_count,
                        usage.candidates_token_count,
                        usage.total_token_count
                    )

                return response.text

            except APIError as e:

                last_error = e

                if e.code not in RETRYABLE_ERRORS:
                    raise

                logger.warning(
                    "Model %s failed: %s",
                    model, e.code
                )

                if attempt == AI_MAX_RETRIES:
                    break

                delay = (
                    AI_RETRY_DELAY * (2 ** attempt)
                    + random.uniform(0, 0.5)
                )

                logger.warning(
                    "Retrying in %.2f seconds",
                    delay
                )

                time.sleep(delay)

        logger.warning(
            "Attempts exhausted for model: %s",
            model
        )

    raise last_error