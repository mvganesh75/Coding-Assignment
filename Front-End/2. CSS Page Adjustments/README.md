# 2. CSS Page Adjustments

## Files Created
- [`task1-table-hover.html`](task1-table-hover.html): Task 1 — Table with black borders (`border: 3px solid #000000`); hovering over the table changes the page's background color.
- [`task2-visibility-display.html`](task2-visibility-display.html): Task 2 — Demonstrates `visibility` (`visible`, `hidden`, `collapse`) and `display` (`none`, `inline`, `block`, `contents`, `list-item`).
- [`task3-smooth-scroll.html`](task3-smooth-scroll.html): Task 3 — Long page with top/bottom navigation links and `scroll-behavior: smooth`.
- [`task4-padding-margin.html`](task4-padding-margin.html): Task 4 — Demonstrates different `padding` and `margin` sizes and their visual difference.
- [`task5-multiple-backgrounds.html`](task5-multiple-backgrounds.html): Task 5 — Multiple layered background images with adjustable `background-size`.

---

## Things to Know

### 1. Difference between `visibility: hidden` and `display: none`
- **`visibility: hidden`**: Hides the element visually, **but it still occupies its space** in the document layout.
- **`display: none`**: Completely removes the element from the normal document flow, so **it takes up zero space** and surrounding elements shift to fill the gap.

### 2. Difference between Inline and Block-Level Elements
- **Block-level elements** (e.g., `<div>`, `<p>`, `<h1>`, `<section>`): Always start on a new line, stretch to fill the full available width, and respect `width`, `height`, `margin`, and `padding` on all sides.
- **Inline elements** (e.g., `<span>`, `<a>`, `<strong>`, `<em>`): Stay on the same line, take only as much width as their content, and ignore `width`/`height` as well as vertical (`top`/`bottom`) margins.

### 3. What are Selectors?
CSS selectors are patterns used to target and select the HTML elements you want to style. Common types include:
- **Simple selectors**: Element (`p`), ID (`#header`), Class (`.card`), Universal (`*`).
- **Combinators**: Descendant (`div p`), Child (`div > p`), Adjacent sibling (`h1 + p`), General sibling (`h1 ~ p`).
- **Pseudo-class / Pseudo-element selectors**: `:hover`, `:focus`, `:nth-child()`, `::before`, `::after`.
- **Attribute selectors**: `input[type="text"]`.

### 4. Which property is used to set the line style for the outline?
- **`outline-style`** (e.g., `outline-style: dashed;`, `solid`, `dotted`, `double`, `none`).
