# 3. CSS Effects

## Files Created
- [`task1-shadows.html`](task1-shadows.html): Task 1 — `box-shadow` and `text-shadow` effects on image cards with hover transitions and cursor styles (`pointer`, `zoom-in`).
- [`task2-animations-pagination.html`](task2-animations-pagination.html): Task 2 — CSS keyframe animation (`animation-name`, `animation-duration`, `animation-iteration-count`, `animation-delay`) and hoverable pagination (both with spaces and without spaces).
- [`task3-positions.html`](task3-positions.html): Task 3 — Demonstrates `position`: `static`, `relative`, `absolute`, `sticky`, and `fixed`.
- [`task4-overflow-scroll.html`](task4-overflow-scroll.html): Task 4 — Handling overflowing content with `overflow: scroll`.
- [`task5-image-opacity.html`](task5-image-opacity.html): Task 5 — Applying `opacity` (`1.0`, `0.5`, `0.25`, and hover transition) to images.

---

## Things to Know

### 1. Understand `position` Properties
| Value | Behavior |
| :--- | :--- |
| **`static`** | Default. Element follows normal document flow; `top`/`right`/`bottom`/`left` have no effect. |
| **`relative`** | Positioned relative to its normal position; still occupies its original space in flow. |
| **`absolute`** | Removed from normal flow; positioned relative to the nearest **positioned ancestor** (non-`static`), or the initial containing block if none exists. |
| **`fixed`** | Removed from normal flow; pinned relative to the **browser viewport** and stays in place during scrolling. |
| **`sticky`** | Hybrid of `relative` and `fixed`; scrolls normally until it reaches a specified threshold (e.g., `top: 12px`), then sticks there within its parent container. |

### 2. What is the CSS Box Model?
Every HTML element is rendered as a rectangular box consisting of four concentric layers (from inside out):
1. **Content**: The actual text, image, or media inside the element (`width` and `height`).
2. **Padding**: Transparent space between the content and the border.
3. **Border**: The line wrapping around the padding and content (`border-width`, `border-style`, `border-color`).
4. **Margin**: Transparent outer space separating the element from neighboring elements.
