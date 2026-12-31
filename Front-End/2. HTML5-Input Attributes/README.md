# 2. HTML5 - Input Attributes & Restrictions

## Files Created
- [`FormElements.html`](FormElements.html): Demonstrates:
  - **Classic input types**: `text`, `password`, `submit`, `reset`, `radio`, `checkbox`, `button`
  - **HTML5 input types**: `number`, `range`, `color`, `date`, `file`, `time`, `month`, `week`, `email`
  - **Input restrictions**: `disabled`, `max`, `maxlength`, `min`, `readonly`, `required`, `size`, `value`
  - **`target` attribute**: `_blank`, `_self`, and targeting a named `<iframe>` (`previewFrame`)
  - **`<iframe>` & `<marquee>`**: Self-contained `srcdoc` iframe and scrolling marquee banner (note: `<marquee>` is deprecated in modern HTML5 and CSS animations are preferred in production).

---

## Good to Know Questions

### 1. Behavior of Input Attributes & Restrictions
- `required`: Prevents form submission if the field is empty.
- `readonly`: Prevents the user from editing the value, **but the value is still submitted** with the form and the field can receive focus.
- `disabled`: Prevents editing, removes focusability, greys out the input, and **its value is NOT submitted** with the form.
- `min` / `max`: Restricts numeric or date/time ranges.
- `maxlength`: Limits the maximum number of characters a user can type.
- `size`: Sets the visible width of the input in characters.
- `value`: Sets the initial/default value of the input.

### 2. Difference between `target="_blank"` and `target="_self"`
- **`target="_self"`** *(default)*: Opens the linked document in the **same** browsing context/tab/frame where the link was clicked.
- **`target="_blank"`**: Opens the linked document in a **new** browser tab or window (best paired with `rel="noopener noreferrer"` for security).
