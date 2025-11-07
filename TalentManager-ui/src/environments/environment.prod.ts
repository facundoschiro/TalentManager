const protocol = location.protocol;
const host = location.host;

export const environment = {
  production: true,
  baseUrl: protocol + '//' + host,
  baseSocket: (protocol === 'https:' ? 'wss://' : 'ws://') + host
};
