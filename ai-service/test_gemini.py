from google import genai
from config import GEMINI_API_KEY
from google.genai.errors import APIError
import time

client = genai.Client(api_key=GEMINI_API_KEY)

models = [
    "gemini-3.5-flash",
    "gemini-3.5-flash-lite",
    "gemini-2.5-flash",
    "gemini-2.5-flash-lite"
]

prompt = """
Act as a technical interviewer.
Generate one medium difficulty Java interview question.
Return only the question.
"""

for model in models:

    print(f"\nTesting model: {model}")

    start_time = time.perf_counter()

    try:
        response = client.models.generate_content(
            model=model,
            contents=prompt
        )

        elapsed_time = time.perf_counter() - start_time

        print("Status: SUCCESS")
        print("Response:", response.text)
        print(f"Response time: {elapsed_time:.2f} seconds")

        usage = response.usage_metadata

        if usage:
            print("Input tokens:", usage.prompt_token_count)
            print("Output tokens:", usage.candidates_token_count)
            print("Total tokens:", usage.total_token_count)

    except APIError as e:
        print("Status: FAILED")
        print("Error code:", e.code)
        print("Error:", e.message)

    print("-" * 50)