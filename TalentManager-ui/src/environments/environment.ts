// This file can be replaced during build by using the `fileReplacements` array.
// `ng build --prod` replaces `environment.ts` with `environment.prod.ts`.
// The list of file replacements can be found in `angular.json`.

const protocol = location.protocol;
const host = location.host.replace("4200", "8080");

export const environment = {
  production: false,
  baseUrl: protocol + '//' + host,
  baseSocket: (protocol === 'https:' ? 'wss://' : 'ws://') + host
};
