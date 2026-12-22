# Notes

## Week 1: token usage per call

Same question sent three times to `GET /ask` (deepseek-flash, temperature 0.3).

| Run | Input tokens | Output tokens | Est. cost (USD) |
| --- | --- | --- | --- |
| 1 | | | |
| 2 | | | |
| 3 | | | |

- **Input stays almost the same.** It is the system prompt plus the same question, tokenised the same way every time.
- **Output varies.** Temperature 0.3 still samples from the model's probability distribution, so wording and length change between runs. Temperature 0 would make it close to repeatable, though providers don't guarantee identical output.
- **Cost is driven by output.** DeepSeek charges 4x more per output token than per input token, so long answers cost more than long questions. Keeping answers short ("Answer briefly") is a cost control as well as a style choice.
- **The logged cost is an upper bound.** It uses peak, cache-miss prices; my evening calls run at off-peak rates (half price), and repeated prompts can hit the cache.
