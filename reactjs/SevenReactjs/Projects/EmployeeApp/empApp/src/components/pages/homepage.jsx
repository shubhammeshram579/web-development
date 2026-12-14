import React from 'react'

const Homepage = ({data}) => {

    console.log(data)
  return (
    <div className='flex items-center justify-center'>
      homepage {data}
    </div>
  )
}

export default Homepage
