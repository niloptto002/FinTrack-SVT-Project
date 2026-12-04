# Manual browser/system test checklist

1. Open `http://localhost:8080/`.
2. Confirm the FinTrack dashboard loads and all four summary cards appear.
3. Add an income transaction with a valid amount and today's date.
4. Confirm the row appears and monthly income/balance update.
5. Add an expense and confirm monthly expenses and balance update.
6. Try amount `0` and a negative amount; confirm browser/server validation prevents invalid data.
7. Try a future date; confirm it is not accepted.
8. Delete a transaction and confirm it disappears.
9. Refresh the page; confirm saved transactions remain.
10. Resize to mobile width and confirm the layout remains usable.

Record actual results, tester, date, browser and any incident/defect in your submission report.
