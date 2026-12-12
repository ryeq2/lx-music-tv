// Modified for unofficial LX Music TV by ryeq2, 2026-12-12. See MODIFICATIONS.md.
import { isTV } from '@/utils/tv'
import { useWindowSize } from '@/utils/hooks'
import { isHorizontalMode } from '../tools'


export default () => {
  const windowSize = useWindowSize()

  return isTV || isHorizontalMode(windowSize.width, windowSize.height)
}
