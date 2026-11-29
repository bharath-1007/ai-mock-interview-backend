from google import genai
from config import GEMINI_API_KEY, GEMINI_MODEL
import time
from google.genai.errors import APIError

client = genai.Client(api_key=GEMINI_API_KEY)

def generate_response(prompt: str):

    max_retries = 3

    for attempt in range(max_retries):

        try:
            response = client.models.generate_content(
                model=GEMINI_MODEL,
                contents=prompt
            )

            return response.text

        except APIError as e:

            if e.code != 503 or attempt == max_retries - 1:
                raise

            delay = 2 ** (attempt + 1)

            print(f"Gemini unavailable. Retrying in {delay} seconds...")

            time.sleep(delay)