# 1. CSS Basics

## Files Created
- [`styles.css`](styles.css): Shared external stylesheet demonstrating CSS comments (`/* ... */`) and base card/layout styles.
- [`task1-2-background.html`](task1-2-background.html): Tasks 1 & 2 — CSS comments, page `background-color`, fixed non-scrolling `background-image` (`background-attachment: fixed`), and `background-size`.
- [`task3-borders.html`](task3-borders.html): Task 3 — Different `border-width`, `border-style` (`solid`, `dashed`, `double`, `dotted`), and `border-color` on each of the 4 sides.
- [`task4-dimensions.html`](task4-dimensions.html): Task 4 — Setting `height` and `width` in `px` and `%`.
- [`task5-typography.html`](task5-typography.html): Task 5 — Different `font-style`, `font-size`, `font-family`, `color`, and `text-align` values.

---

## Things to Know

### 1. Importance of HTML `<!DOCTYPE>`
- `<!DOCTYPE html>` is an instruction to the web browser about which version of HTML the page is written in (HTML5).
- It ensures the browser renders the page in **Standards Mode** rather than **Quirks Mode**, preventing inconsistent box-model, layout, and CSS rendering across different browsers.

### 2. Syntax to Link an External Style Sheet
Place a `<link>` tag inside the `<head>` section of the HTML document:
```html
<link rel="stylesheet" href="styles.css" />
```
- `rel="stylesheet"`: Specifies the relationship between the HTML document and the linked file.
- `href="styles.css"`: Specifies the path/URL to the CSS file.
