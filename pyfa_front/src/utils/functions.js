function copyProperties(source, destination) {
    for (const key in source) {
      if (source.hasOwnProperty(key)) {
        destination[key] = source[key];
      }
    }
  }
  

  export default copyProperties;