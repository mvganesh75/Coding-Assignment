const counter = {
  _count: 0,

  get value() {
    return this._count;
  },

  set value(newValue) {
    if (typeof newValue !== "number" || Number.isNaN(newValue)) {
      throw new TypeError("Counter value must be a valid number.");
    }
    this._count = newValue;
  },

  increment() {
    this.value = this.value + 1;
  }
};

console.log("Initial value:", counter.value);
counter.increment();
counter.increment();
console.log("After two increments:", counter.value);

counter.value = 10;
console.log("After setting to 10:", counter.value);
