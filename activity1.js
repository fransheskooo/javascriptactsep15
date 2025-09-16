// ACCESSING ELEMENTS
const h1Element = document.getElementById('mainTitle');
console.log(h1Element);

const pElements = document.getElementsByClassName('info');
console.log(pElements);

const firstDiv = document.querySelector('div');
console.log(firstDiv);

// DOM MANIPULATION
const element = document.getElementById('mainTitle');

const parent = element.parentNode;
console.log('Parent node:', parent);

const childNodes = parent.childNodes;
console.log('Child nodes:', childNodes);

const firstChild = parent.firstChild;
console.log('First child:', firstChild);

const lastChild = parent.lastChild;
console.log('Last child:', lastChild);

const nextSibling = element.nextSibling;
console.log('Next sibling:', nextSibling);

const previousSibling = element.previousSibling;
console.log('Previous sibling:', previousSibling);

const nextElementSibling = element.nextElementSibling;
console.log('Next element sibling:', nextElementSibling);

const previousElementSibling = element.previousElementSibling;
console.log('Previous element sibling:', previousElementSibling);
