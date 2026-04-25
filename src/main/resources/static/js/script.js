// change of work theme start
let currentTheme = getTheme();
// Initial run

document.addEventListener('DOMContentLoaded', () => {
  changeTheme();
});

//TODO
function changeTheme() {
  // set to web page
  changePageTheme(currentTheme, currentTheme);

  //   set the listner to change theme button
  const changeThemeButton = document.querySelector('#theme_change_button');

  changeThemeButton.addEventListener('click', (event) => {
    console.log('button clicked');
    let oldTheme = currentTheme;
    if (currentTheme === 'dark') {
      // theme light
      currentTheme = 'light';
    } else {
      //theme dark
      currentTheme = 'dark';
    }
    changePageTheme(currentTheme, oldTheme);
  });
}
// Set theme to localstorage
function setTheme(theme) {
  localStorage.setItem('theme', theme);
}
// get theme from localstorage
function getTheme() {
  let theme = localStorage.getItem('theme');
  return theme ? theme : 'light';
  //   if (theme) return theme;
  //   else return 'light';
}
// Change current page theme
function changePageTheme(theme, oldTheme) {
  // update theme in localstorage
  setTheme(currentTheme);
  // removed the current theme
  document.querySelector('html').classList.remove(oldTheme);
  // set the cuurent theme
  document.querySelector('html').classList.add(theme);
  // change the text of theme button
  document
    .querySelector('#theme_change_button')
    .querySelector('span').textContent = theme == 'light' ? 'Dark' : 'Light';
}
// Change theme End //

// Perfect code Start

// console.log('script loaded');

// // Get the current theme from local storage
// let currentTheme = getTheme();

// // Initial run to set the theme on page load
// document.addEventListener('DOMContentLoaded', () => {
//   changeTheme();
// });

// function changeTheme() {
//   // Set the theme on the web page
//   changePageTheme(currentTheme);

//   // Set the listener to the change theme button
//   const changeThemeButton = document.querySelector('#theme_change_button');
//   changeThemeButton.addEventListener('click', () => {
//     console.log('button clicked');

//     const oldTheme = currentTheme;
//     if (currentTheme === 'dark') {
//       currentTheme = 'light';
//     } else {
//       currentTheme = 'dark';
//     }
//     changePageTheme(currentTheme, oldTheme);
//   });
// }

// // Set theme to local storage
// function setTheme(theme) {
//   localStorage.setItem('theme', theme);
// }

// // Get theme from local storage
// function getTheme() {
//   let theme = localStorage.getItem('theme');
//   return theme ? theme : 'light';
// }

// // Change the current page theme
// function changePageTheme(theme, oldTheme) {
//   // Update theme in local storage
//   setTheme(theme);

//   // Remove the old theme class from the <html> element if provided
//   if (oldTheme) {
//     document.querySelector('html').classList.remove(oldTheme);
//   }

//   // Add the new theme class to the <html> element
//   document.querySelector('html').classList.add(theme);

//   // Change the text of the theme button
//   document.querySelector('#theme_change_button span').textContent =
//     theme === 'light' ? 'Dark' : 'Light';
// }
// // perfrct code end//

// for time and date
