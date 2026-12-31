# 4. CSS Compatibility

## Files Created
- [`task1-table-layout.html`](task1-table-layout.html): Task 1 — Compares `table-layout: fixed` with `table-layout: auto` (default/non-fixed behavior).
- [`task2-list-styles.html`](task2-list-styles.html): Task 2 — Lists demonstrating `list-style-type` (`disc`, `circle`, `square`, `decimal`, `upper-roman`, `lower-alpha`, `none`).
- [`task3-css-grid.html`](task3-css-grid.html): Task 3 — Different CSS Grid types (equal `1fr` columns, asymmetric spanning columns, and `grid-template-areas`).
- [`task4-hero-image.html`](task4-hero-image.html): Task 4 — Responsive Hero Image banner with gradient overlay and call-to-action button.
- [`task5-viewport-media-queries.html`](task5-viewport-media-queries.html): Task 5 — Viewport meta tag, responsive CSS Grid, `@media` query breakpoints, responsive `<img>`, and responsive `<video>` container.

---

## Things to Know

### 1. Understand Table Structure
An HTML table is structured using semantic row and section elements:
- `<table>`: Outer container for the table.
- `<thead>`: Groups header row(s).
- `<tbody>`: Groups main data rows.
- `<tfoot>`: Groups summary/footer row(s).
- `<tr>`: Table row.
- `<th>`: Table header cell (bold and centered by default).
- `<td>`: Table data cell.

### 2. Explain Cell Padding and Cell Spacing
- **Cell Padding** (HTML `cellpadding` attribute / CSS `padding` on `th, td`): The space **inside** each cell, between the cell's content and its border.
- **Cell Spacing** (HTML `cellspacing` attribute / CSS `border-spacing` on `table` when `border-collapse: separate`): The space **between** adjacent table cells.

### 3. What are Form Attributes?
Attributes on the `<form>` element control how and where form data is sent and validated:
- `action`: URL where form data is submitted.
- `method`: HTTP method used (`GET` or `POST`).
- `target`: Where to display the response (`_self`, `_blank`, or named `<iframe>`).
- `enctype`: Encoding type for `POST` requests (e.g., `multipart/form-data` for file uploads).
- `autocomplete`: `on` or `off` for browser autofill.
- `novalidate`: Disables built-in HTML5 validation on submit.
