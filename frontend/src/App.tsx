import './App.css';

import { useQuery } from '@tanstack/react-query';

import { getGreetingOptions } from './shared/api/@tanstack/react-query.gen';

function App() {
  const { data, error } = useQuery(getGreetingOptions());
  if (error) {
    return <div>Error: {error.message}</div>;
  }

  return <p>{data?.message}</p>;
}

export default App;
